package com.aljawad.sons.billingads

import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.View
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

object AddsHelper {

    fun loadBannerAd(context: Context, adView: AdView) {
        if (ProManager.isProUser(context)) {
            adView.visibility = View.GONE
            return
        }
        adView.visibility = View.VISIBLE
        MobileAds.initialize(context)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)
    }

    fun requestAdds(activity: Activity, adsUnitId: String) {
        if (ProManager.isProUser(activity)) {
            Log.v("AdMob", "User is Pro. Skipping interstitial ad.")
            return
        }
        MobileAds.initialize(activity)
        loadInterstitialAd(activity, adsUnitId)
    }

    fun loadInterstitialAd(activity: Activity, adsUnitId: String) {
        if (ProManager.isProUser(activity)) {
            Log.v("AdMob", "User is Pro. Skipping interstitial ad.")
            return
        }
        var mInterstitialAd: InterstitialAd? = null
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            activity,
            adsUnitId,
            adRequest,
            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(interstitialAd: InterstitialAd) {
                    mInterstitialAd = interstitialAd

                    Log.v("AdMob", "Interstitial ad loaded")

                    mInterstitialAd?.fullScreenContentCallback =
                        object : FullScreenContentCallback() {

                            override fun onAdDismissedFullScreenContent() {
                                Log.v("AdMob", "Ad closed")
                                mInterstitialAd = null
//                                loadInterstitialAd()
                            }

                            override fun onAdFailedToShowFullScreenContent(
                                adError: AdError
                            ) {
                                Log.v("AdMob", "Failed to show: ${adError.message}")
                                mInterstitialAd = null
                            }

                            override fun onAdShowedFullScreenContent() {
                                Log.v("AdMob", "Ad opened")
//                                mInterstitialAd?.show(ac)
                            }

                            override fun onAdImpression() {
                                Log.v("AdMob", "Ad impression")
                            }

                            override fun onAdClicked() {
                                Log.v("AdMob", "Ad clicked")
                            }
                        }

                    mInterstitialAd?.show(activity)
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    Log.v("AdMob", "Failed to load: ${loadAdError.message}")
                    mInterstitialAd = null
                }
            }
        )
    }
}
