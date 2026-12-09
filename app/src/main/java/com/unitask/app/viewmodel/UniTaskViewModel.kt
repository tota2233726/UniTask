package com.unitask.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.unitask.app.data.model.*
import com.unitask.app.data.repository.MockRepository
import java.time.LocalDate

/** Developer: Mohamed Maher Shehda Fayyad. Holds shared UI state for Stage 02. */
class UniTaskViewModel : ViewModel() {
    var student by mutableStateOf<Student?>(null)
        private set
    var assignments by mutableStateOf(MockRepository.assignments())
        private set
    var notes by mutableStateOf(MockRepository.notes())
        private set
    var darkMode by mutableStateOf(false)
        private set
    var reminders by mutableStateOf(true)
        private set
    val courses = MockRepository.courses
    val todayClasses = MockRepository.todayClasses
    private var nextTaskId = 5L
    private var nextNoteId = 4L

    fun signIn(email: String, name: String = "") {
        student = Student(name.trim().ifBlank { email.substringBefore('@').replaceFirstChar { it.uppercase() } }, email.trim())
    }

    fun signOut() { student = null }
    fun changeDarkMode(enabled: Boolean) { darkMode = enabled }
    fun changeReminders(enabled: Boolean) { reminders = enabled }

    fun saveTask(id: Long?, title: String, course: String, dueDate: LocalDate) {
        if (id == null) assignments = assignments + Assignment(nextTaskId++, title.trim(), course, dueDate)
        else assignments = assignments.map { if (it.id == id) it.copy(title = title.trim(), course = course, dueDate = dueDate) else it }
    }
    fun toggleTask(id: Long) {
        assignments = assignments.map { if (it.id == id) it.copy(completed = !it.completed) else it }
    }
    fun deleteTask(id: Long) { assignments = assignments.filterNot { it.id == id } }

    fun saveNote(id: Long?, course: String, title: String, body: String) {
        if (id == null) notes = notes + CourseNote(nextNoteId++, course, title.trim(), body.trim())
        else notes = notes.map { if (it.id == id) it.copy(course = course, title = title.trim(), body = body.trim()) else it }
    }
    fun deleteNote(id: Long) { notes = notes.filterNot { it.id == id } }
}
