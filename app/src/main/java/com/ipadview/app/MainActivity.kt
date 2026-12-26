package com.ipadview.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

import rikka.shizuku.Shizuku

class MainActivity : Activity() {

    private val requestCode = 100
    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(18, 20, 30))
        }

        val title = TextView(this).apply {
            text = "iPad View"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        info = TextView(this).apply {
            text = "iPad View\nDisplay Manager"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(10, 30, 10, 30)
        }

        val connect = Button(this).apply {
            text = "Connect Shizuku"
            setOnClickListener {
                if (Shizuku.checkSelfPermission() ==
                    android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    readDisplay()
                } else {
                    Shizuku.requestPermission(requestCode)
                }
            }
        }

        val reset = Button(this).apply {
            text = "Restore Original Display"
            setOnClickListener {
                execute("wm size reset && wm density reset")
                info.text = "Original display restored"
            }
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(connect)
        layout.addView(reset)

        setContentView(layout)
    }

    private fun execute(command: String) {
        try {
            val process = Shizuku.newProcess(
                arrayOf("sh", "-c", command), null, null
            )
            process.waitFor()
        } catch (e: Exception) {
            info.text = "Error: ${e.message}"
        }
    }

    private fun readDisplay() {
        try {
            val process = Shizuku.newProcess(
                arrayOf("sh", "-c", "wm size; wm density"),
                null, null
            )
            val result = process.inputStream.bufferedReader().readText()
            info.text = result
        } catch (e: Exception) {
            info.text = "Could not read display settings"
        }
    }
}
