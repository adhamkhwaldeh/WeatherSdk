package com.aljawad.sons.billingads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class BillingManager(
    private val context: Context,
    private val onPurchaseUpdated: (Boolean) -> Unit,
) : PurchasesUpdatedListener {
    private val billingClient: BillingClient =
        BillingClient
            .newBuilder(context)
            .setListener(this)
            .enablePendingPurchases(
                PendingPurchasesParams.newBuilder().enablePrepaidPlans().build(),
            ).build()

    companion object {
        const val PRODUCT_ID_PRO = "pro_subscription"
        private const val TAG = "BillingManager"
    }

    private val coroutineScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    init {
        startConnection()
    }

    private fun startConnection() {
        billingClient.startConnection(
            object : BillingClientStateListener {
                override fun onBillingSetupFinished(billingResult: BillingResult) {
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        Log.d(TAG, "Billing setup finished successfully.")
                        queryPurchases()
                    } else {
                        Log.w(TAG, "Billing setup failed: ${billingResult.debugMessage}")
                    }
                }

                override fun onBillingServiceDisconnected() {
                    Log.w(TAG, "Billing service disconnected. Trying to reconnect...")
                }
            },
        )
    }

    override fun onPurchasesUpdated(
        billingResult: BillingResult,
        purchases: List<Purchase>?,
    ) {
        if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && purchases != null) {
            for (purchase in purchases) {
                handlePurchase(purchase)
            }
        } else if (billingResult.responseCode == BillingClient.BillingResponseCode.USER_CANCELED) {
            Log.d(TAG, "User canceled purchase.")
        } else {
            Log.w(TAG, "Purchase update error: ${billingResult.debugMessage}")
        }
    }

    fun queryPurchases() {
        coroutineScope.launch(Dispatchers.IO) {
            val params =
                QueryPurchasesParams
                    .newBuilder()
                    .setProductType(BillingClient.ProductType.SUBS)
                    .build()

            billingClient.queryPurchasesAsync(params) { billingResult, purchases ->
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    var isPro = false
                    for (purchase in purchases) {
                        if (purchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
                            if (purchase.products.contains(PRODUCT_ID_PRO)) {
                                isPro = true
                                handlePurchase(purchase)
                            }
                        }
                    }
                    ProManager.setProUser(context, isPro)
                    coroutineScope.launch(Dispatchers.Main) {
                        onPurchaseUpdated(isPro)
                    }
                }
            }
        }
    }

    private fun handlePurchase(purchase: Purchase) {
        if (purchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
            if (!purchase.isAcknowledged) {
                val acknowledgePurchaseParams =
                    AcknowledgePurchaseParams
                        .newBuilder()
                        .setPurchaseToken(purchase.purchaseToken)
                        .build()
                coroutineScope.launch(Dispatchers.IO) {
                    billingClient.acknowledgePurchase(acknowledgePurchaseParams) { billingResult ->
                        if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                            Log.d(TAG, "Purchase acknowledged successfully.")
                            ProManager.setProUser(context, true)
                            coroutineScope.launch(Dispatchers.Main) {
                                onPurchaseUpdated(true)
                            }
                        }
                    }
                }
            } else {
                ProManager.setProUser(context, true)
                coroutineScope.launch(Dispatchers.Main) {
                    onPurchaseUpdated(true)
                }
            }
        }
    }

    fun launchBillingFlow(activity: Activity) {
        coroutineScope.launch(Dispatchers.IO) {
            val queryProductDetailsParams =
                QueryProductDetailsParams
                    .newBuilder()
                    .setProductList(
                        listOf(
                            QueryProductDetailsParams.Product
                                .newBuilder()
                                .setProductId(PRODUCT_ID_PRO)
                                .setProductType(BillingClient.ProductType.SUBS)
                                .build(),
                        ),
                    ).build()

            billingClient.queryProductDetailsAsync(queryProductDetailsParams) { billingResult, productDetailResult ->
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK &&
                    !productDetailResult.productDetailsList.isNullOrEmpty()
                ) {
                    val productDetails = productDetailResult.productDetailsList[0]
                    val offerToken =
                        productDetails.subscriptionOfferDetails?.get(0)?.offerToken
                            ?: return@queryProductDetailsAsync

                    val productDetailsParamsList =
                        listOf(
                            BillingFlowParams.ProductDetailsParams
                                .newBuilder()
                                .setProductDetails(productDetails)
                                .setOfferToken(offerToken)
                                .build(),
                        )

                    val billingFlowParams =
                        BillingFlowParams
                            .newBuilder()
                            .setProductDetailsParamsList(productDetailsParamsList)
                            .build()

                    coroutineScope.launch(Dispatchers.Main) {
                        billingClient.launchBillingFlow(activity, billingFlowParams)
                    }
                } else {
                    Log.w(TAG, "Failed to query product details: ${billingResult.debugMessage}")
                }
            }
        }
    }

    fun endConnection() {
        coroutineScope.cancel()
        billingClient.endConnection()
    }
}
