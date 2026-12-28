package com.smartclass.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class JournalActivity : Activity() {

    private val names = mutableListOf<String>()
    private val grades = mutableListOf<Int>()
    private lateinit var table: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(16, 20, 16, 20)

        val title = TextView(this)
        title.text = "SMART CLASS PRO — ЖУРНАЛ"
        title.textSize = 23f
        title.setTextColor(Color.BLUE)
        title.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "Ному насаби хонанда"

        val add = Button(this)
        add.text = "Иловаи хонанда"

        table = LinearLayout(this)
        table.orientation = LinearLayout.VERTICAL

        add.setOnClickListener {
            val name = input.text.toString().trim()
            if (name.isNotEmpty()) {
                names.add(name)
                grades.add(5)
                input.text.clear()
                showTable()
            }
        }

        root.addView(title)
        root.addView(input)
        root.addView(add)
        root.addView(table)

        setContentView(root)
    }

    private fun showTable() {
        table.removeAllViews()

        names.forEachIndexed { index, name ->
            val row = LinearLayout(this)
            row.gravity = Gravity.CENTER_VERTICAL

            val student = TextView(this)
            student.text = "${index + 1}. $name"
            student.textSize = 16f

            val minus = Button(this)
            minus.text = "−"

            val grade = TextView(this)
            grade.text = grades[index].toString()
            grade.textSize = 20f

            val plus = Button(this)
            plus.text = "+"

            minus.setOnClickListener {
                if (grades[index] > 1) {
                    grades[index]--
                    showTable()
                }
            }

            plus.setOnClickListener {
                if (grades[index] < 10) {
                    grades[index]++
                    showTable()
                }
            }

            row.addView(student)
            row.addView(minus)
            row.addView(grade)
            row.addView(plus)

            table.addView(row)
        }
    }
}
