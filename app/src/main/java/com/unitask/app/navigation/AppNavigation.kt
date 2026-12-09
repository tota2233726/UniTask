package com.unitask.app.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.*
import com.unitask.app.ui.screens.*
import com.unitask.app.viewmodel.UniTaskViewModel

private const val LOGIN = "login"
private enum class Screen(val route: String, val label: String, val icon: ImageVector) {
    Home("home", "Home", Icons.Default.Home),
    Tasks("tasks", "Tasks", Icons.Default.Assignment),
    Notes("notes", "Notes", Icons.Default.EditNote),
    Profile("profile", "Profile", Icons.Default.Person)
}

@Composable
fun AppNavigation(model: UniTaskViewModel) {
    val navController = rememberNavController()
    val entry by navController.currentBackStackEntryAsState()
    val route = entry?.destination?.route
    var addTask by rememberSaveable { mutableStateOf(false) }
    var addNote by rememberSaveable { mutableStateOf(false) }
    fun navigate(screen: Screen) {
        navController.navigate(screen.route) {
            popUpTo(Screen.Home.route) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }
    LaunchedEffect(route, model.student) {
        if (route != null && route != LOGIN && model.student == null) {
            navController.navigate(LOGIN) { popUpTo(navController.graph.id) { inclusive = true }; launchSingleTop = true }
        }
    }
    Scaffold(containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = if (route == LOGIN || route == null) WindowInsets(0, 0, 0, 0) else ScaffoldDefaults.contentWindowInsets,
        bottomBar = {
            if (route != LOGIN && model.student != null) NavigationBar {
                Screen.entries.forEach { screen -> NavigationBarItem(modifier = Modifier.testTag("nav-${screen.route}"), selected = route == screen.route, onClick = { navigate(screen) }, icon = { Icon(screen.icon, contentDescription = null) }, label = { Text(screen.label) }) }
            }
        }
    ) { padding ->
        NavHost(navController, startDestination = LOGIN, modifier = Modifier.padding(padding).consumeWindowInsets(padding).fillMaxSize()) {
            composable(LOGIN) { LoginScreen { email, name ->
                model.signIn(email, name)
                navController.navigate(Screen.Home.route) { popUpTo(LOGIN) { inclusive = true } }
            } }
            composable(Screen.Home.route) { DashboardScreen(model, { navigate(Screen.Tasks) }, { addTask = true; navigate(Screen.Tasks) }, { addNote = true; navigate(Screen.Notes) }) }
            composable(Screen.Tasks.route) { TasksScreen(model, addTask) { addTask = false } }
            composable(Screen.Notes.route) { NotesScreen(model, addNote) { addNote = false } }
            composable(Screen.Profile.route) { ProfileScreen(model) {
                model.signOut()
                addTask = false
                addNote = false
                Screen.entries.forEach { navController.clearBackStack(it.route) }
                navController.navigate(LOGIN) { popUpTo(navController.graph.id) { inclusive = true }; launchSingleTop = true }
            } }
        }
    }
}
