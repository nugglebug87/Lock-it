package com.amberrose.lockit

import android.app.Service
import android.content.Intent
import android.media.AudioManager
import android.os.IBinder

/**
 * Demonstration-only volume clamp. Android may change volume through other routes,
 * and users can stop or uninstall an ordinary app. Production enforcement needs
 * managed-device provisioning and policy controls.
 */
class VolumeGuardService : Service() {
    private val audio by lazy { getSystemService(AUDIO_SERVICE) as AudioManager }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val max = audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        val cap = (max * 0.35f).toInt().coerceAtLeast(1)
        if (audio.getStreamVolume(AudioManager.STREAM_MUSIC) > cap) {
            audio.setStreamVolume(AudioManager.STREAM_MUSIC, cap, 0)
        }
        stopSelf(startId)
        return START_NOT_STICKY
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
