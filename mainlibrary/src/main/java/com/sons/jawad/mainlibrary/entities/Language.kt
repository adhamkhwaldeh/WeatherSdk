package com.sons.jawad.mainlibrary.entities

import com.sons.jawad.mainlibrary.R
import com.sons.jawad.mainlibrary.enums.LangEnum

/**
 * Created by Adhamkh on 2018-01-05.
 */
class Language constructor(
    val resDisplayName: Int,
    val languageCode: String,
    val siteCode: String,
    val langEnum: LangEnum,
) {
    companion object {
        fun newInstance(): Language = Language(R.string.English, "en", "en", LangEnum.ENGLISH)
    }
}
