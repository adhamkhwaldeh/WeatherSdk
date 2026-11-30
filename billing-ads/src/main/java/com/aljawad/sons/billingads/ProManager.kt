package com.aljawad.sons.billingads

import android.content.Context

object ProManager {
    private const val PREF_NAME = "pro_subscription_prefs"
    private const val KEY_IS_PRO = "is_pro_user"

    fun isProUser(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_IS_PRO, false)
    }

    fun setProUser(context: Context, isPro: Boolean) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_IS_PRO, isPro).apply()
    }
}
