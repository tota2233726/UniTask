package com.unitask.app.ui.screens

import android.util.Patterns
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.input.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import com.unitask.app.ui.components.IconTile
import com.unitask.app.ui.components.ContentCard

@Composable
fun LoginScreen(onSignIn: (String, String) -> Unit) {
    var register by rememberSaveable { mutableStateOf(false) }
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var error by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().safeDrawingPadding().imePadding().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Spacer(Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IconTile(Icons.Default.School)
            Text("UniTask", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        }
        Text("Your student companion", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
        Text(if (register) "Create your account" else "Welcome back!", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Plan your classes, stay ahead of deadlines and keep your notes together.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        ContentCard {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = !register, onClick = { register = false; error = "" }, label = { Text("Login") }, modifier = Modifier.weight(1f))
                FilterChip(selected = register, onClick = { register = true; error = "" }, label = { Text("Register") }, modifier = Modifier.weight(1f))
            }
            if (register) OutlinedTextField(name, { name = it }, label = { Text("Full name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(email, { email = it; error = "" }, label = { Text("Email address") }, leadingIcon = { Icon(Icons.Default.Email, null) }, singleLine = true, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), isError = error.isNotEmpty())
            OutlinedTextField(password, { password = it; error = "" }, label = { Text("Password") }, leadingIcon = { Icon(Icons.Default.Lock, null) }, singleLine = true, modifier = Modifier.fillMaxWidth(), visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), trailingIcon = { IconButton(onClick = { showPassword = !showPassword }) { Icon(if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility, if (showPassword) "Hide password" else "Show password") } })
            if (error.isNotEmpty()) Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            Button(onClick = {
                error = when {
                    register && name.isBlank() -> "Enter your name."
                    !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Enter a valid email address."
                    password.length < 6 -> "Use at least 6 characters."
                    else -> ""
                }
                if (error.isEmpty()) onSignIn(email, if (register) name else "")
            }, modifier = Modifier.fillMaxWidth().height(52.dp)) { Text(if (register) "Create account" else "Sign in") }
            TextButton(onClick = { onSignIn("student@example.com", "Mohamed") }, modifier = Modifier.fillMaxWidth()) { Text("Try demo account") }
        }
        Text("Stage 02 · Local demo only. No credentials are stored or sent.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
