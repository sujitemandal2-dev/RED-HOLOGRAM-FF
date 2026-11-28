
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

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.BLACK)

        val title = TextView(this)
        title.text = "RED HOLOGRAM"
        title.textSize = 30f
        title.setTextColor(Color.RED)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "FREE FIRE MAX COMPANION"
        subtitle.setTextColor(Color.WHITE)
        subtitle.textSize = 16f

        val start = Button(this)
        start.text = "START FREE FIRE MAX"

        start.setOnClickListener {
            val game = packageManager
                .getLaunchIntentForPackage("com.dts.freefiremax")

            if (game != null) {
                startActivity(game)
            } else {
                Toast.makeText(
                    this,
                    "Game not found",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(start)

        setContentView(layout)
    }
}
