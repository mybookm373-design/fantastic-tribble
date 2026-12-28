package com.smartclass.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 30, 24, 30)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "SMART CLASS PRO"
        title.textSize = 30f
        title.setTextColor(Color.rgb(20, 65, 120))
        title.gravity = Gravity.CENTER

        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "ЭЛЕКТРОНИИ ЖУРНАЛИ МАКТАБ"
        subtitle.textSize = 16f
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val buttons = listOf(
            "Синфҳо",
            "Хонандагон",
            "Журнали баҳоҳо",
            "Ҳозиршавӣ",
            "Ҳисобот",
            "Танзимот"
        )

        buttons.forEach { name ->
            val button = Button(this)
            button.text = name
            layout.addView(button)
        }

        setContentView(layout)
    }
}
