package com.sons.jawad.mainlibrary.modelHelper

import com.sons.jawad.mainlibrary.R
import com.sons.jawad.mainlibrary.entities.Language
import com.sons.jawad.mainlibrary.enums.LangEnum
import java.util.*

class LanguageHelper {
    companion object {
        fun getLanguageList(): List<Language> {
            val languages =
                Vector<Language>().apply {
                    addElement(Language(R.string.Arabic, "ar", "ar", LangEnum.ARABIC))
                    addElement(Language(R.string.English, "en", "en", LangEnum.ENGLISH))
                    addElement(Language(R.string.Albanian, "sq", "sqi", LangEnum.ENGLISH))
                    addElement(Language(R.string.Armenian, "hy", "hye", LangEnum.ENGLISH))
                    addElement(Language(R.string.Azerbaijan, "az", "aze", LangEnum.ENGLISH))
                    addElement(Language(R.string.Belarusian, "be", "bel", LangEnum.ENGLISH))
                    addElement(Language(R.string.Bosnian, "bs", "bs", LangEnum.ENGLISH))
                    addElement(Language(R.string.BrazilianPortuguese, "pt,BR", "br", LangEnum.ENGLISH))
                    addElement(Language(R.string.Bulgarian, "bg", "bg", LangEnum.ENGLISH))
                    addElement(Language(R.string.Chinese, "zh", "zh", LangEnum.ENGLISH))
                    addElement(Language(R.string.Croatian, "hr", "hr", LangEnum.ENGLISH))
                    addElement(Language(R.string.Czech, "cs", "cs", LangEnum.ENGLISH))
                    addElement(Language(R.string.Danish, "da", "da", LangEnum.ENGLISH))
                    addElement(Language(R.string.Dutch, "nl", "nl", LangEnum.ENGLISH))
                    addElement(Language(R.string.Estonian, "et", "et", LangEnum.ENGLISH))
                    addElement(Language(R.string.Faroese, "fo", "fao", LangEnum.ENGLISH))
                    addElement(Language(R.string.Finnish, "fi", "fi", LangEnum.ENGLISH))
                    addElement(Language(R.string.French, "fr", "fr", LangEnum.ENGLISH))
                    addElement(Language(R.string.Georgian, "ka", "ka", LangEnum.ENGLISH))
                    addElement(Language(R.string.German, "de", "de", LangEnum.ENGLISH))
                    addElement(Language(R.string.Greek, "el", "el", LangEnum.ENGLISH))
                    addElement(Language(R.string.Hungarian, "hu", "hu", LangEnum.ENGLISH))
                    addElement(Language(R.string.Icelandic, "is", "isl", LangEnum.ENGLISH))
                    addElement(Language(R.string.Indonesian, "in", "id", LangEnum.ENGLISH))
                    addElement(Language(R.string.Italian, "it", "it", LangEnum.ENGLISH))
                    addElement(Language(R.string.Japanese, "ja", "ja", LangEnum.ENGLISH))
                    addElement(Language(R.string.Kazakh, "kk", "kaz", LangEnum.ENGLISH))
                    addElement(Language(R.string.Korean, "ko", "ko", LangEnum.ENGLISH))
                    addElement(Language(R.string.Latvian, "lv", "lv", LangEnum.ENGLISH))
                    addElement(Language(R.string.Lithuanian, "lt", "it", LangEnum.ENGLISH))
                    addElement(Language(R.string.Macedonian, "mk", "mk", LangEnum.ENGLISH))
                    addElement(Language(R.string.Malay, "ms", "ms", LangEnum.ENGLISH))
//              Moldavian

                    addElement(Language(R.string.Montenegrin, "mo", "me", LangEnum.ENGLISH))
                    addElement(Language(R.string.Norwegian, "no", "no", LangEnum.ENGLISH))
                    addElement(Language(R.string.Polish, "pl", "pl", LangEnum.ENGLISH))
                    addElement(Language(R.string.Portuguese, "pt", "pt", LangEnum.ENGLISH))

                    addElement(Language(R.string.Romanian, "ro", "ro", LangEnum.ENGLISH))
                    addElement(Language(R.string.Russian, "ru", "ru", LangEnum.ENGLISH))

                    addElement(Language(R.string.Serbian, "sr", "sr", LangEnum.ENGLISH))
                    addElement(Language(R.string.Slovak, "sk", "sk", LangEnum.ENGLISH))
                    addElement(Language(R.string.Slovenian, "sl", "sl", LangEnum.ENGLISH))
                    addElement(Language(R.string.Spanish, "es", "es", LangEnum.ENGLISH))

                    addElement(Language(R.string.Swahili, "sw", "sw", LangEnum.ENGLISH))
                    addElement(Language(R.string.Swedish, "sv", "sv", LangEnum.ENGLISH))
                    addElement(Language(R.string.Thai, "th", "th", LangEnum.ENGLISH))
                    addElement(Language(R.string.Turkish, "tr", "tr", LangEnum.ENGLISH))
                    addElement(Language(R.string.Ukrainian, "uk", "ukr", LangEnum.ENGLISH))
                    addElement(Language(R.string.Vietnamese, "vi", "vi", LangEnum.ENGLISH))
                }
            return languages
        }
    }
}
