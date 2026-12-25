package com.aljawad.sons.billingads

import android.app.Activity
import android.content.Context
import com.aljawad.sons.billingads.AddsHelper

object AdRequestManager {
    private const val FIVE_MINUTES_IN_MS = 5 * 60 * 1000L
    private const val PREFS_NAME = "ad_request_prefs"
    private const val KEY_LAST_AD_REQUEST_TIME = "last_ad_request_time"
    private var lastAdRequestTime: Long = 0L

    @JvmOverloads
    fun requestAdds(
        activity: Activity,
        adsUnitId: String,
        minIntervalMs: Long = FIVE_MINUTES_IN_MS
    ) {
        val prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val lastTimeInPrefs = prefs.getLong(KEY_LAST_AD_REQUEST_TIME, 0L)
        val currentTime = System.currentTimeMillis()

        val effectiveLastTime = maxOf(lastAdRequestTime, lastTimeInPrefs)

        if (currentTime - effectiveLastTime >= minIntervalMs) {
            lastAdRequestTime = currentTime
            prefs.edit().putLong(KEY_LAST_AD_REQUEST_TIME, currentTime).apply()
            AddsHelper.requestAdds(activity, adsUnitId)
        }
    }
}
