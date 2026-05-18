package com.vidyarthibus.utils
import android.content.Context
import android.media.AudioManager
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KannadaTTSManager @Inject constructor(@ApplicationContext private val context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var isKannada = false
    private val audio = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private var originalVol = 0

    init {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val locale = Locale("kn", "IN")
                val result = tts?.isLanguageAvailable(locale) ?: TextToSpeech.LANG_NOT_SUPPORTED
                if (result >= TextToSpeech.LANG_AVAILABLE) {
                    tts?.language = locale; isKannada = true
                } else {
                    tts?.language = Locale.ENGLISH
                }
                isReady = true
            }
        }
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(id: String?) {}
            override fun onDone(id: String?) { restoreVolume() }
            override fun onError(id: String?) { restoreVolume() }
        })
    }

    fun speak(text: String, fallback: String = text) {
        if (!isReady) return
        originalVol = audio.getStreamVolume(AudioManager.STREAM_ALARM)
        audio.setStreamVolume(AudioManager.STREAM_ALARM,
            audio.getStreamMaxVolume(AudioManager.STREAM_ALARM), 0)
        tts?.speak(if (isKannada) text else fallback, TextToSpeech.QUEUE_FLUSH, null, "vid_tts")
    }

    private fun restoreVolume() {
        audio.setStreamVolume(AudioManager.STREAM_ALARM, originalVol, 0)
    }
}