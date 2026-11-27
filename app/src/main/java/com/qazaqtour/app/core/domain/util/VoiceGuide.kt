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
    @Volatile private var isShutdown = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (!isShutdown && status == TextToSpeech.SUCCESS) {
                val targetLocale = when (AppLanguage.current()) {
                    AppLanguage.RU -> Locale.forLanguageTag("ru-RU")
                    AppLanguage.KK -> Locale.forLanguageTag("kk-KZ")
                    AppLanguage.EN -> Locale.forLanguageTag("en-US")
                }
                var res = tts?.setLanguage(targetLocale)
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    res = tts?.setLanguage(Locale.forLanguageTag("ru-RU"))
                }
                isReady = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    fun speak(message: String) {
        if (!isShutdown && isReady && message.isNotBlank()) {
            tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "qt_voice_${System.currentTimeMillis()}")
        }
    }

    fun shutdown() {
        isShutdown = true
        isReady = false
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
