package com.unitask.app.data.model

import java.time.LocalDate

data class Student(val name: String, val email: String)
data class Assignment(val id: Long, val title: String, val course: String, val dueDate: LocalDate, val completed: Boolean = false)
data class CourseNote(val id: Long, val course: String, val title: String, val body: String)
data class ClassSession(val course: String, val time: String, val room: String)
