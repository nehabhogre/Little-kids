package com.example.data

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class AudioHelper(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var isInitialized = false

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private var hindiSupported = false
    private var pendingHindiText: String? = null

    init {
        try {
            tts = TextToSpeech(context.applicationContext, this)
        } catch (e: Exception) {
            Log.e("AudioHelper", "Error creating TTS", e)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isInitialized = true
            tts?.setSpeechRate(0.85f) // Child-friendly slow pace
            tts?.setPitch(1.1f) // Pleasant child-friendly tone

            // Check Hindi support
            val hindiResult = tts?.isLanguageAvailable(Locale("hi", "IN"))
            hindiSupported = hindiResult != null &&
                    hindiResult != TextToSpeech.LANG_MISSING_DATA &&
                    hindiResult != TextToSpeech.LANG_NOT_SUPPORTED

            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    if (utteranceId == "en_phrase" && pendingHindiText != null) {
                        val next = pendingHindiText
                        pendingHindiText = null
                        if (next != null) {
                            speakHindiInternal(next)
                            return
                        }
                    }
                    _isSpeaking.value = false
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _isSpeaking.value = false
                }
            })
        }
    }

    fun speakEnglish(text: String, isMuted: Boolean = false) {
        if (isMuted || !isInitialized || text.isBlank()) return
        stop()
        tts?.language = Locale.US
        tts?.setSpeechRate(0.85f)
        val params = Bundle()
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, params, "en_only")
    }

    fun speakHindi(text: String, isMuted: Boolean = false) {
        if (isMuted || !isInitialized || text.isBlank()) return
        stop()
        speakHindiInternal(text)
    }

    private fun speakHindiInternal(text: String) {
        if (hindiSupported) {
            tts?.language = Locale("hi", "IN")
        } else {
            tts?.language = Locale.US
        }
        tts?.setSpeechRate(0.82f)
        val params = Bundle()
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, params, "hi_only")
    }

    fun speakBilingual(english: String, hindi: String, isMuted: Boolean = false) {
        if (isMuted || !isInitialized) return
        stop()
        pendingHindiText = hindi
        tts?.language = Locale.US
        tts?.setSpeechRate(0.85f)
        val params = Bundle()
        tts?.speak(english, TextToSpeech.QUEUE_FLUSH, params, "en_phrase")
    }

    fun stop() {
        pendingHindiText = null
        if (isInitialized) {
            try {
                tts?.stop()
            } catch (e: Exception) {
                Log.e("AudioHelper", "Error stopping TTS", e)
            }
        }
        _isSpeaking.value = false
    }

    fun release() {
        stop()
        try {
            tts?.shutdown()
        } catch (e: Exception) {
            Log.e("AudioHelper", "Error releasing TTS", e)
        }
        tts = null
    }
}
