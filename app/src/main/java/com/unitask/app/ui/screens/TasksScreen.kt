package com.unitask.app.ui.screens

import android.app.DatePickerDialog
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.unitask.app.data.model.Assignment
import com.unitask.app.ui.components.*
import com.unitask.app.viewmodel.UniTaskViewModel
import java.time.LocalDate

@Composable
fun TasksScreen(model: UniTaskViewModel, openAdd: Boolean, onAddHandled: () -> Unit) {
    var filter by rememberSaveable { mutableStateOf("All") }
    var editorId by rememberSaveable { mutableStateOf<Long?>(null) }
    var deleteId by rememberSaveable { mutableStateOf<Long?>(null) }
    LaunchedEffect(openAdd) { if (openAdd) { editorId = -1L; onAddHandled() } }
    val visible = model.assignments.filter { filter == "All" || (filter == "Done" && it.completed) || (filter == "Pending" && !it.completed) }.sortedWith(compareBy<Assignment> { it.completed }.thenBy { it.dueDate })
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(20.dp))
        ScreenHeading("Tasks & assignments", "Manage your deadlines in one place.")
        Spacer(Modifier.height(12.dp))
        Button(onClick = { editorId = -1L }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Add, null); Spacer(Modifier.width(6.dp)); Text("New assignment") }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("All", "Pending", "Done").forEach { option -> FilterChip(selected = filter == option, onClick = { filter = option }, label = { Text(option) }) }
        }
        Text("${model.assignments.count { it.completed }} of ${model.assignments.size} completed", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(8.dp))
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
            if (visible.isEmpty()) item { EmptyMessage("No assignments in this list.") }
            items(visible, key = { it.id }) { task ->
                ContentCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = task.completed, onCheckedChange = { model.toggleTask(task.id) })
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(task.title, fontWeight = FontWeight.SemiBold, textDecoration = if (task.completed) TextDecoration.LineThrough else TextDecoration.None)
                            Text(task.course, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        IconButton(onClick = { editorId = task.id }) { Icon(Icons.Default.Edit, "Edit ${task.title}") }
                        IconButton(onClick = { deleteId = task.id }) { Icon(Icons.Default.DeleteOutline, "Delete ${task.title}") }
                    }
                    Text(if (task.completed) "Completed" else "Due ${task.dueDate.displayDate()}", modifier = Modifier.padding(start = 12.dp), color = if (task.completed) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
    editorId?.let { id ->
        TaskEditor(model.assignments.find { it.id == id }, model.courses, onDismiss = { editorId = null }, onSave = { title, course, date -> model.saveTask(id.takeIf { it != -1L }, title, course, date); editorId = null })
    }
    deleteId?.let { id -> AlertDialog(onDismissRequest = { deleteId = null }, title = { Text("Delete assignment?") }, text = { Text("This removes the assignment from your list.") }, confirmButton = { TextButton(onClick = { model.deleteTask(id); deleteId = null }) { Text("Delete") } }, dismissButton = { TextButton(onClick = { deleteId = null }) { Text("Cancel") } }) }
}

@Composable
private fun TaskEditor(task: Assignment?, courses: List<String>, onDismiss: () -> Unit, onSave: (String, String, LocalDate) -> Unit) {
    var title by rememberSaveable(task?.id) { mutableStateOf(task?.title ?: "") }
    var course by rememberSaveable(task?.id) { mutableStateOf(task?.course ?: courses.first()) }
    var dateText by rememberSaveable(task?.id) { mutableStateOf((task?.dueDate ?: LocalDate.now()).toString()) }
    val date = LocalDate.parse(dateText)
    val context = LocalContext.current
    AlertDialog(onDismissRequest = onDismiss, title = { Text(if (task == null) "New assignment" else "Edit assignment") }, text = {
        Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(title, { title = it }, label = { Text("Assignment title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Text("Course", style = MaterialTheme.typography.labelMedium)
            CoursePicker(courses, course) { course = it }
            OutlinedButton(onClick = { DatePickerDialog(context, { _, year, month, day -> dateText = LocalDate.of(year, month + 1, day).toString() }, date.year, date.monthValue - 1, date.dayOfMonth).show() }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.CalendarToday, null); Spacer(Modifier.width(8.dp)); Text(date.displayDate()) }
        }
    }, confirmButton = { Button(onClick = { onSave(title, course, date) }, enabled = title.isNotBlank()) { Text("Save") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } })
}
