package com.smartclass.pro

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 30, 24, 30)

        val title = TextView(this)
        title.text = "SMART CLASS PRO"
        title.textSize = 30f
        title.gravity = Gravity.CENTER
        layout.addView(title)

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

            button.setOnClickListener {
                when (name) {
                    "Синфҳо" ->
                        startActivity(Intent(this, ClassesActivity::class.java))

                    "Хонандагон" ->
                        startActivity(Intent(this, StudentsActivity::class.java))
"Журнали баҳоҳо" ->
    startActivity(Intent(this, JournalActivity::class.java))
                    else ->
                        Toast.makeText(
                            this,
                            "Қисм дар ҳоли сохтан аст",
                            Toast.LENGTH_SHORT
                        ).show()
                }
            }

            layout.addView(button)
        }

        setContentView(layout)
    }
}
