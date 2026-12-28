package com.smartclass.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class StudentsActivity : Activity() {

    private val students = mutableListOf<String>()
    private lateinit var studentList: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 25, 20, 20)

        val title = TextView(this)
        title.text = "ИДОРАКУНИИ ХОНАНДАГОН"
        title.textSize = 23f
        title.setTextColor(Color.BLUE)
        title.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "Ному насаби хонанда"

        val addButton = Button(this)
        addButton.text = "Илова кардани хонанда"

        studentList = LinearLayout(this)
        studentList.orientation = LinearLayout.VERTICAL

        addButton.setOnClickListener {
            val name = input.text.toString().trim()

            if (name.isNotEmpty() && !students.contains(name)) {
                students.add(name)
                showStudents()
                input.text.clear()
            } else {
                Toast.makeText(
                    this,
                    "Ному насабро ворид кунед",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(input)
        layout.addView(addButton)
        layout.addView(studentList)

        setContentView(layout)
    }

    private fun showStudents() {
        studentList.removeAllViews()

        students.forEachIndexed { index, name ->
            val item = TextView(this)
            item.text = "${index + 1}. $name"
            item.textSize = 19f
            item.setPadding(12, 14, 12, 14)
            studentList.addView(item)
        }
    }
}
