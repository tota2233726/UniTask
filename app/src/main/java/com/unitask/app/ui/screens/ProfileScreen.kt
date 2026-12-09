package com.unitask.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.unitask.app.ui.components.*
import com.unitask.app.viewmodel.UniTaskViewModel

@Composable
fun ProfileScreen(model: UniTaskViewModel, onLogout: () -> Unit) {
    var confirmLogout by rememberSaveable { mutableStateOf(false) }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { ScreenHeading("Profile & settings", "Make UniTask work for you.") }
        item { ContentCard {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconTile(Icons.Default.Person)
                Column(Modifier.weight(1f)) {
                    Text(model.student?.name ?: "Student", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(model.student?.email ?: "", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Student account", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
            }
        } }
        item { SectionHeading("Preferences") }
        item { ContentCard {
            SettingRow(Icons.Default.DarkMode, "Dark mode", "Switch the app appearance", model.darkMode, model::changeDarkMode)
            HorizontalDivider()
            SettingRow(Icons.Default.Notifications, "Reminders", "Demo notification preference", model.reminders, model::changeReminders)
        } }
        item { SectionHeading("About") }
        item { ContentCard {
            Text("UniTask · Student Companion", fontWeight = FontWeight.SemiBold)
            Text("Version 0.2.0 | Stage 02", style = MaterialTheme.typography.bodySmall)
            Text("Developer: Mohamed Maher Shehda Fayyad", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("Data is temporary in this version. Cloud sync and persistent storage are planned for later stages.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        } }
        item { OutlinedButton(onClick = { confirmLogout = true }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Logout, null); Spacer(Modifier.width(8.dp)); Text("Log out") } }
    }
    if (confirmLogout) AlertDialog(onDismissRequest = { confirmLogout = false }, title = { Text("Log out?") }, text = { Text("Return to the login screen.") }, confirmButton = { TextButton(modifier = Modifier.testTag("confirm-logout"), onClick = { confirmLogout = false; onLogout() }) { Text("Log out") } }, dismissButton = { TextButton(onClick = { confirmLogout = false }) { Text("Cancel") } })
}

@Composable
private fun SettingRow(icon: ImageVector, title: String, subtitle: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        IconTile(icon)
        Column(Modifier.weight(1f)) { Text(title, fontWeight = FontWeight.Medium); Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
