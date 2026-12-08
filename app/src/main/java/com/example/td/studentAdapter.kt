package com.example.td
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class StudentAdapter(
    context: Context,
    private val students: MutableList<StudentGrade>
) : ArrayAdapter<StudentGrade>(
    context,
    0,
    students
) {

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val rowView = convertView ?: LayoutInflater
            .from(context)
            .inflate(R.layout.student_item, parent,
                false)

        val student = students[position]

        val initial = rowView.findViewById<TextView>(
            R.id.studentInitial
        )

        val name = rowView.findViewById<TextView>(
            R.id.studentName
        )

        val subject = rowView.findViewById<TextView>(
            R.id.studentSubject
        )

        val grade = rowView.findViewById<TextView>(
            R.id.studentGrade
        )

        initial.text = student.studentName
            .firstOrNull()?.uppercase() ?: "?"

        name.text = student.studentName
        subject.text = student.subject
        grade.text = student.grade.toString()

        return rowView
    }
}