package com.unitask.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.SystemBarStyle
import androidx.compose.runtime.SideEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.unitask.app.navigation.AppNavigation
import com.unitask.app.ui.theme.UniTaskTheme
import com.unitask.app.viewmodel.UniTaskViewModel

/** UniTask - Developer: Mohamed Maher Shehda Fayyad. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val model: UniTaskViewModel = viewModel()
            SideEffect {
                val style = if (model.darkMode) SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                else SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }
            UniTaskTheme(model.darkMode) { AppNavigation(model) }
        }
    }
}
