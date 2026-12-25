package com.aljawad.sons.billingads

import android.content.Context
import android.os.Handler
import android.os.Looper
import com.aljawad.sons.billingads.ProManager
import com.android.billingclient.api.*
import com.android.billingclient.api.BillingClient.BillingResponseCode.*
import com.android.billingclient.api.BillingClient.ProductType.*
import kotlinx.coroutines.flow.MutableStateFlow

class ProBilling(private val app: Context) {
    companion object {
        const val SUB = "pro_subscription"
        const val LIFE = "pro_lifetime"
    }

    data class Plan(val label: String, val product: ProductDetails, val token: String?)
    data class State(val owned: String? = null, val pending: Boolean = false,
                     val plans: List<Plan> = emptyList(), val error: Boolean = false)

    val state = MutableStateFlow(State())
    private val main = Handler(Looper.getMainLooper())
    private var connecting = false
    private var generation = 0
    private val client = BillingClient.newBuilder(app)
        .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
        .enableAutoServiceReconnection()
        .setListener { result, _ ->
            main.post {
                if (result.responseCode in listOf(OK, ITEM_ALREADY_OWNED, USER_CANCELED)) refresh()
                else failed()
            }
        }.build()

    private fun failed() {
        state.value = state.value.copy(error = true, plans = emptyList())
    }

    fun refresh() {
        if (connecting) return
        if (client.isReady) return sync()
        connecting = true
        client.startConnection(object : BillingClientStateListener {
            override fun onBillingServiceDisconnected() {
                connecting = false
                failed()
            }
            override fun onBillingSetupFinished(result: BillingResult) {
                connecting = false
                if (result.responseCode == OK) sync() else failed()
            }
        })
    }

    private fun sync() {
        val id = ++generation
        val purchases = mutableListOf<Purchase>()
        var remaining = 2
        var error = false
        for (type in listOf(INAPP, SUBS)) {
            val query = QueryPurchasesParams.newBuilder().setProductType(type).build()
            client.queryPurchasesAsync(query) { result, items ->
                main.post {
                    if (generation != id) return@post
                    if (result.responseCode != OK) error = true
                    else purchases += items.filter { (if (type == INAPP) LIFE else SUB) in it.products }
                    if (--remaining != 0) return@post
                    val paid = purchases.filter { it.purchaseState == Purchase.PurchaseState.PURCHASED }
                    val owned = listOf(LIFE, SUB).firstOrNull { sku -> paid.any { sku in it.products } }
                    if (!error || owned != null) ProManager.setProUser(app, owned != null)
                    paid.filterNot { it.isAcknowledged }.forEach { acknowledge(it, 0) }
                    val pending = purchases.any { it.purchaseState == Purchase.PurchaseState.PENDING }
                    state.value = State(owned, pending, error = error)
                    if (!error && owned == null && !pending) loadPlans(id)
                }
            }
        }
    }

    private fun acknowledge(purchase: Purchase, attempt: Int) {
        val params = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.purchaseToken).build()
        client.acknowledgePurchase(params) { result ->
            if (result.responseCode != OK && attempt < 4) {
                main.postDelayed({ acknowledge(purchase, attempt + 1) }, 5000L shl attempt)
            }
        }
    }

    private fun loadPlans(id: Int) {
        val plans = mutableListOf<Plan>()
        var remaining = 2
        for ((sku, type) in listOf(SUB to SUBS, LIFE to INAPP)) {
            val product = QueryProductDetailsParams.Product.newBuilder()
                .setProductId(sku).setProductType(type).build()
            val query = QueryProductDetailsParams.newBuilder().setProductList(listOf(product)).build()
            client.queryProductDetailsAsync(query) { result, details ->
                main.post {
                    if (generation != id) return@post
                    val item = details.productDetailsList.firstOrNull { it.productId == sku }
                    if (result.responseCode == OK && item != null) {
                        if (sku == LIFE) {
                            item.oneTimePurchaseOfferDetails?.let {
                                plans += Plan("Lifetime · ${it.formattedPrice} once", item, it.offerToken)
                            }
                        } else {
                            for (offer in item.subscriptionOfferDetails.orEmpty()) {
                                if (offer.offerId != null) continue
                                val phase = offer.pricingPhases.pricingPhaseList.singleOrNull() ?: continue
                                val period = when (phase.billingPeriod) {
                                    "P1M" -> "month"
                                    "P1Y" -> "year"
                                    else -> continue
                                }
                                plans += Plan("${phase.formattedPrice} / $period · auto-renews", item, offer.offerToken)
                            }
                        }
                    }
                    if (--remaining == 0) state.value = State(plans = plans.toList(), error = plans.isEmpty())
                }
            }
        }
    }

    fun buy(activity: android.app.Activity, plan: Plan) {
        if (plan !in state.value.plans) return
        val item = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(plan.product)
        plan.token?.let { item.setOfferToken(it) }
        val params = BillingFlowParams.newBuilder().setProductDetailsParamsList(listOf(item.build())).build()
        when (client.launchBillingFlow(activity, params).responseCode) {
            OK, USER_CANCELED -> Unit
            ITEM_ALREADY_OWNED -> refresh()
            else -> failed()
        }
    }
}
