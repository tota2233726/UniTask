package com.unitask.app.data.repository

import com.unitask.app.data.model.*
import java.time.LocalDate

/** Stage 02 sample data. No network or database is used. */
object MockRepository {
    val courses = listOf("Mobile Apps", "Databases", "Computer Networks", "Software Engineering")

    fun assignments() = listOf(
        Assignment(1, "Compose UI project", courses[0], LocalDate.now().plusDays(1)),
        Assignment(2, "SQL practice worksheet", courses[1], LocalDate.now().plusDays(3)),
        Assignment(3, "Network architecture review", courses[2], LocalDate.now().plusDays(5)),
        Assignment(4, "Read project requirements", courses[3], LocalDate.now(), true)
    )

    fun notes() = listOf(
        CourseNote(1, courses[0], "Jetpack Compose basics", "Composable functions describe UI. State changes trigger recomposition."),
        CourseNote(2, courses[1], "Normalization", "Reduce redundancy using functional dependencies and normal forms."),
        CourseNote(3, courses[2], "OSI model", "Review the seven layers and their responsibilities.")
    )

    val todayClasses = listOf(
        ClassSession(courses[0], "09:00 AM", "Lab 2"),
        ClassSession(courses[1], "11:30 AM", "Room 104")
    )
}
