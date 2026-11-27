package com.qazaqtour.app.core.domain.util

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.Locale

enum class AppLanguage(val code: String) {
    RU("ru"),
    KK("kk"),
    EN("en");

    companion object {
        fun fromCode(code: String): AppLanguage = when (code.lowercase()) {
            "kk" -> KK
            "en" -> EN
            else -> RU
        }

        fun apply(setting: String) {
            val localeList = when (setting.lowercase()) {
                "system" -> LocaleListCompat.getEmptyLocaleList()
                "kk" -> LocaleListCompat.forLanguageTags("kk")
                "en" -> LocaleListCompat.forLanguageTags("en")
                "ru" -> LocaleListCompat.forLanguageTags("ru")
                else -> LocaleListCompat.getEmptyLocaleList()
            }
            AppCompatDelegate.setApplicationLocales(localeList)
        }

        fun current(): AppLanguage {
            val appLocales = AppCompatDelegate.getApplicationLocales()
            if (!appLocales.isEmpty) {
                val tag = appLocales.get(0)?.language?.lowercase()
                if (tag != null && (tag == "ru" || tag == "kk" || tag == "en")) {
                    return fromCode(tag)
                }
            }
            val defaultLang = Locale.getDefault().language.lowercase()
            return if (defaultLang == "kk" || defaultLang == "en") fromCode(defaultLang) else RU
        }
    }
}
