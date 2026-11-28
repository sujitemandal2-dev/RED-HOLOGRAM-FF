
package com.redhologram.ff

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(Color.rgb(8, 0, 0))
        }

        val title = TextView(this).apply {
            text = "RED HOLOGRAM"
            textSize = 30f
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "FREE FIRE MAX COMPANION"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val start = Button(this).apply {
            text = "START FREE FIRE MAX"
            setTextColor(Color.RED)
            setOnClickListener {
                val game = packageManager
                    .getLaunchIntentForPackage("com.dts.freefiremax")

                if (game != null) {
                    startActivity(game)
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Free Fire MAX not found",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)

        val space = Space(this)
        layout.addView(space, LinearLayout.LayoutParams(1, 35))

        layout.addView(start)

        setContentView(layout)
    }
}
