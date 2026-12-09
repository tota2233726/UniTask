package com.unitask.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.unitask.app.data.model.CourseNote
import com.unitask.app.ui.components.*
import com.unitask.app.viewmodel.UniTaskViewModel

@Composable
fun NotesScreen(model: UniTaskViewModel, openAdd: Boolean, onAddHandled: () -> Unit) {
    var selectedCourse by rememberSaveable { mutableStateOf("All courses") }
    var editorId by rememberSaveable { mutableStateOf<Long?>(null) }
    var deleteId by rememberSaveable { mutableStateOf<Long?>(null) }
    LaunchedEffect(openAdd) { if (openAdd) { editorId = -1L; onAddHandled() } }
    val notes = model.notes.filter { selectedCourse == "All courses" || it.course == selectedCourse }
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(20.dp))
        ScreenHeading("Course notes", "Keep your lecture ideas organized.")
        Spacer(Modifier.height(12.dp))
        Button(onClick = { editorId = -1L }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Add, null); Spacer(Modifier.width(6.dp)); Text("New note") }
        CoursePicker(listOf("All courses") + model.courses, selectedCourse) { selectedCourse = it }
        Spacer(Modifier.height(8.dp))
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
            if (notes.isEmpty()) item { EmptyMessage("No notes yet. Add one to start reviewing.") }
            notes.groupBy { it.course }.forEach { (course, group) ->
                item(key = "course-$course") { SectionHeading(course) }
                items(group, key = { it.id }) { note ->
                    ContentCard {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            IconTile(Icons.Default.EditNote)
                            Text(note.title, modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
                            IconButton(onClick = { editorId = note.id }) { Icon(Icons.Default.Edit, "Edit ${note.title}") }
                            IconButton(onClick = { deleteId = note.id }) { Icon(Icons.Default.DeleteOutline, "Delete ${note.title}") }
                        }
                        Text(note.body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
    editorId?.let { id -> NoteEditor(model.notes.find { it.id == id }, model.courses, selectedCourse, { editorId = null }, { course, title, body -> model.saveNote(id.takeIf { it != -1L }, course, title, body); selectedCourse = "All courses"; editorId = null }) }
    deleteId?.let { id -> AlertDialog(onDismissRequest = { deleteId = null }, title = { Text("Delete note?") }, text = { Text("This removes your note from the list.") }, confirmButton = { TextButton(onClick = { model.deleteNote(id); deleteId = null }) { Text("Delete") } }, dismissButton = { TextButton(onClick = { deleteId = null }) { Text("Cancel") } }) }
}

@Composable
private fun NoteEditor(note: CourseNote?, courses: List<String>, preferredCourse: String, onDismiss: () -> Unit, onSave: (String, String, String) -> Unit) {
    var course by rememberSaveable(note?.id) { mutableStateOf(note?.course ?: preferredCourse.takeIf { it in courses } ?: courses.first()) }
    var title by rememberSaveable(note?.id) { mutableStateOf(note?.title ?: "") }
    var body by rememberSaveable(note?.id) { mutableStateOf(note?.body ?: "") }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (note == null) "New note" else "Edit note") }, text = {
        Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            CoursePicker(courses, course) { course = it }
            OutlinedTextField(title, { title = it }, label = { Text("Note title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(body, { body = it }, label = { Text("Lecture notes") }, minLines = 4, modifier = Modifier.fillMaxWidth())
        }
    }, confirmButton = { Button(onClick = { onSave(course, title, body) }, enabled = title.isNotBlank() && body.isNotBlank()) { Text("Save") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } })
}
