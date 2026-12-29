package com.amberrose.lockit

import android.app.Activity
import android.content.Intent
import android.media.AudioManager
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val audio by lazy { getSystemService(AUDIO_SERVICE) as AudioManager }
    private val maxMusic by lazy { audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(18,18,20)
        window.navigationBarColor = android.graphics.Color.rgb(18,18,20)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 48, 28, 28); setBackgroundColor(android.graphics.Color.rgb(18,18,20))
        }
        fun label(text: String, size: Float, color: Int) = TextView(this).apply {
            this.text = text; textSize = size; setTextColor(color); gravity = Gravity.CENTER
        }
        root.addView(label("LOCK-IT", 32f, 0xFFE5E5E5.toInt()))
        root.addView(label("YOUR CHILD, YOUR RULES.\nWE JUST HELP ENFORCE THEM.", 12f, 0xFFB9B9B9.toInt()))
        root.addView(label("VOLUME LIMIT", 18f, 0xFFE5E5E5.toInt()).apply { setPadding(0,56,0,12) })
        val current = audio.getStreamVolume(AudioManager.STREAM_MUSIC)
        val slider = SeekBar(this).apply {
            max = 100; progress = if (maxMusic == 0) 0 else current * 100 / maxMusic
        }
        root.addView(slider)
        val percent = label("${slider.progress}%", 20f, 0xFFE5E5E5.toInt())
        root.addView(percent)
        slider.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar?, p: Int, user: Boolean) {
                percent.text = "${p}%"
                if (user) audio.setStreamVolume(AudioManager.STREAM_MUSIC, (maxMusic * p / 100f).toInt(), 0)
            }
            override fun onStartTrackingTouch(s: SeekBar?) {}
            override fun onStopTrackingTouch(s: SeekBar?) {}
        })
        val enforce = Button(this).apply { text = "ENABLE VOLUME GUARD" }
        enforce.setOnClickListener { startService(Intent(this, VolumeGuardService::class.java)); Toast.makeText(this, "Prototype guard started", Toast.LENGTH_SHORT).show() }
        root.addView(enforce)
        root.addView(label("BEDTIME LOCK", 18f, 0xFFE5E5E5.toInt()).apply { setPadding(0,42,0,8) })
        root.addView(label("Bedtime scheduling and device-owner kiosk enforcement are planned features. This screen is not a device lock.", 14f, 0xFFB9B9B9.toInt()))
        root.addView(label("IMPORTANT: Standard Android apps cannot guarantee uninstall-proof controls. Strong enforcement requires managed-device / device-owner provisioning.", 12f, 0xFFFF7777.toInt()).apply { setPadding(0,36,0,0) })
        setContentView(root)
    }
}
