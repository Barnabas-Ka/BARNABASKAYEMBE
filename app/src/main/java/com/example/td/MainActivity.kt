package com.example.td

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast

data class StudentGrade(
    val studentName: String,
    val subject: String,
    val grade: Double
)

class MainActivity : Activity() {

    private val studentGrades = mutableListOf<StudentGrade>()
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val studentNameEditText = findViewById<EditText>(R.id.studentName)
        val subjectEditText = findViewById<EditText>(R.id.subject)
        val gradeEditText = findViewById<EditText>(R.id.grade)
        val addButton = findViewById<Button>(R.id.addButton)
        val studentListView = findViewById<ListView>(R.id.studentList)

        adapter = StudentAdapter(this, studentGrades)
        studentListView.adapter = adapter

        addButton.setOnClickListener {
            val name = studentNameEditText.text.toString().trim()
            val subjectName = subjectEditText.text.toString().trim()
            val gradeValue = gradeEditText.text.toString().toDoubleOrNull()

            if (name.isEmpty() || subjectName.isEmpty() || gradeValue == null) {
                Toast.makeText(
                    this,
                    "Please enter valid information",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val student = StudentGrade(
                studentName = name,
                subject = subjectName,
                grade = gradeValue
            )

            studentGrades.add(student)
            adapter.notifyDataSetChanged()

            studentNameEditText.text.clear()
            subjectEditText.text.clear()
            gradeEditText.text.clear()

            Toast.makeText(
                this,
                "Student added successfully",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}