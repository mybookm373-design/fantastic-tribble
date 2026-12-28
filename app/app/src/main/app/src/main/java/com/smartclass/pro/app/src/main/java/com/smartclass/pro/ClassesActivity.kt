package com.smartclass.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class ClassesActivity : Activity() {

    private val classes = mutableListOf<String>()
    private lateinit var list: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 30, 20, 20)

        val title = TextView(this)
        title.text = "ИДОРАКУНИИ СИНФҲО"
        title.textSize = 24f
        title.setTextColor(Color.BLUE)
        title.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "Масалан: 10А"

        val add = Button(this)
        add.text = "Илова кардани синф"

        list = LinearLayout(this)
        list.orientation = LinearLayout.VERTICAL

        add.setOnClickListener {
            val name = input.text.toString().trim()

            if (name.isNotEmpty() && !classes.contains(name)) {
                classes.add(name)
                showClasses()
                input.text.clear()
            } else {
                Toast.makeText(
                    this,
                    "Номи синфро дуруст ворид кунед",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(input)
        layout.addView(add)
        layout.addView(list)

        setContentView(layout)
    }

    private fun showClasses() {
        list.removeAllViews()

        classes.forEach { name ->
            val item = TextView(this)
            item.text = "📚 $name"
            item.textSize = 20f
            item.setPadding(12, 15, 12, 15)
            list.addView(item)
        }
    }
}
