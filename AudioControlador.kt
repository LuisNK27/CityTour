package com.citytour.multimedia

import android.content.Context
import android.media.MediaPlayer

class AudioGuiaController(private val context: Context) {

    private var mediaPlayer: MediaPlayer? = null
    private var estaPausado: Boolean = false

    // Reproducir o reanudar (si estaba en pausa)
    fun reproducirOReanudar(audioResId: Int) {
        if (mediaPlayer != null && estaPausado) {
            mediaPlayer?.start()
            estaPausado = false
            return
        }

        detener()
        mediaPlayer = MediaPlayer.create(context, audioResId).apply {
            setOnCompletionListener {
                this@AudioGuiaController.detener()
            }
            start()
        }
        estaPausado = false
    }

    // Pausar reproducción
    fun pausar() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.pause()
                estaPausado = true
            }
        }
    }

    // Detener por completo y liberar recursos
    fun detener() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.stop()
            }
            it.release()
        }
        mediaPlayer = null
        estaPausado = false
    }
}