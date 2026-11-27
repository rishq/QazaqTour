package com.qazaqtour.app.core.domain.util

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * Lightweight multi-language voice-guidance helper using Android TextToSpeech
 * for hands-free hiking milestones and navigation alerts.
 */
class VoiceGuide(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val targetLocale = when (AppLanguage.current()) {
                    AppLanguage.RU -> Locale("ru", "RU")
                    AppLanguage.KK -> Locale("kk", "KZ")
                    AppLanguage.EN -> Locale("en", "US")
                }
                var res = tts?.setLanguage(targetLocale)
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    res = tts?.setLanguage(Locale("ru", "RU"))
                }
                isReady = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    fun speak(message: String) {
        if (isReady && message.isNotBlank()) {
            tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "qt_voice_${System.currentTimeMillis()}")
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
