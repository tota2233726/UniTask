package com.unitask.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.unitask.app.ui.components.*
import com.unitask.app.viewmodel.UniTaskViewModel
import java.time.LocalDate

@Composable
fun DashboardScreen(model: UniTaskViewModel, onTasks: () -> Unit, onAddTask: () -> Unit, onAddNote: () -> Unit) {
    val pending = model.assignments.filterNot { it.completed }.sortedBy { it.dueDate }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { ScreenHeading("Hello, ${model.student?.name?.substringBefore(' ') ?: "Student"}!", "Today · ${LocalDate.now().displayDate()}") }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer), shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Your study snapshot", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column { Text("${model.todayClasses.size}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold); Text("Classes today") }
                        Column { Text("${pending.size}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold); Text("Pending tasks") }
                        Column { Text("${model.notes.size}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold); Text("Notes") }
                    }
                }
            }
        }
        item { Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = onAddTask, modifier = Modifier.weight(1f)) { Icon(Icons.Default.Add, null); Spacer(Modifier.width(4.dp)); Text("Add task") }
            OutlinedButton(onClick = onAddNote, modifier = Modifier.weight(1f)) { Icon(Icons.Default.EditNote, null); Spacer(Modifier.width(4.dp)); Text("Add note") }
        } }
        item { SectionHeading("Today's classes") }
        items(model.todayClasses.size) { index ->
            val session = model.todayClasses[index]
            ContentCard { Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconTile(Icons.Default.School)
                Column(Modifier.weight(1f)) { Text(session.course, fontWeight = FontWeight.SemiBold); Text(session.room, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall) }
                Text(session.time, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            } }
        }
        item { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { SectionHeading("Upcoming deadlines"); Spacer(Modifier.weight(1f)); TextButton(onClick = onTasks) { Text("View all") } } }
        if (pending.isEmpty()) item { EmptyMessage("All caught up! No pending assignments.") }
        items(pending.take(3).size) { index ->
            val task = pending[index]
            ContentCard { Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconTile(Icons.Default.Assignment)
                Column(Modifier.weight(1f)) { Text(task.title, fontWeight = FontWeight.SemiBold); Text(task.course, style = MaterialTheme.typography.bodySmall) }
                Text(task.dueDate.displayDate(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            } }
        }
    }
}
