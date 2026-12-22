
package com.nexora.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(5, 8, 20))
        }

        val title = TextView(this).apply {
            text = "NEXORA"
            textSize = 38f
            setTextColor(Color.rgb(150, 90, 255))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "MINECRAFT JAVA LAUNCHER"
            textSize = 16f
            setTextColor(Color.rgb(40, 160, 255))
            gravity = Gravity.CENTER
        }

        val play = Button(this).apply {
            text = "PLAY"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "NEXORA Launcher UI Ready!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(play)

        setContentView(layout)
    }
}
