package com.example.pipboyenergy.ui.screens

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.pipboyenergy.data.model.StaticNoiseLevel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext

internal suspend fun playBrownNoise(level: StaticNoiseLevel): Boolean = withContext(Dispatchers.IO) {
    val sampleRate = 22_050
    val channelMask = AudioFormat.CHANNEL_OUT_MONO
    val encoding = AudioFormat.ENCODING_PCM_16BIT
    val minBufferSize = AudioTrack.getMinBufferSize(sampleRate, channelMask, encoding)
    if (minBufferSize <= 0) return@withContext false

    var track: AudioTrack? = null
    try {
        val audioTrack = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setSampleRate(sampleRate)
                    .setChannelMask(channelMask)
                    .setEncoding(encoding)
                    .build()
            )
            .setBufferSizeInBytes(maxOf(minBufferSize, 8_192))
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()
        track = audioTrack
        audioTrack.setVolume(if (level == StaticNoiseLevel.QUIET) 0.06f else 0.12f)
        audioTrack.play()

        val samples = ShortArray(2_048)
        val random = java.util.Random()
        var brown = 0.0
        while (currentCoroutineContext().isActive) {
            for (index in samples.indices) {
                val white = random.nextDouble(-1.0, 1.0)
                brown = (brown + white * 0.02) * 0.998
                samples[index] = (brown * 60_000.0).toInt().coerceIn(-32_768, 32_767).toShort()
            }
            if (audioTrack.write(samples, 0, samples.size, AudioTrack.WRITE_BLOCKING) < 0) {
                return@withContext false
            }
        }
        true
    } catch (_: IllegalStateException) {
        false
    } finally {
        track?.let { audioTrack ->
            try {
                if (audioTrack.playState == AudioTrack.PLAYSTATE_PLAYING) audioTrack.stop()
            } finally {
                audioTrack.release()
            }
        }
    }
}
