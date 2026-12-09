package com.unitask.app

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.assertIsDisplayed
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import android.graphics.Bitmap
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class NavigationTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun fiveScreensAndLogout() {
        compose.onNodeWithText("Welcome back!").assertIsDisplayed()
        capture("01-login")
        compose.onNodeWithText("Try demo account").performScrollTo().performClick()
        compose.onNodeWithText("Hello, Mohamed!").assertIsDisplayed()
        capture("02-dashboard")
        compose.onNodeWithTag("nav-tasks").performClick()
        compose.onNodeWithText("Tasks & assignments").assertIsDisplayed()
        capture("03-tasks")
        compose.onNodeWithTag("nav-notes").performClick()
        compose.onNodeWithText("Course notes").assertIsDisplayed()
        capture("04-notes")
        compose.onNodeWithTag("nav-profile").performClick()
        compose.onNodeWithText("Profile & settings").assertIsDisplayed()
        capture("05-profile")
        compose.onNode(hasScrollAction()).performScrollToNode(hasText("Log out"))
        compose.onNodeWithText("Log out").performClick()
        compose.onNodeWithTag("confirm-logout").performClick()
        compose.onNodeWithText("Welcome back!").assertIsDisplayed()
    }

    private fun capture(name: String) {
        compose.waitForIdle()
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        instrumentation.waitForIdleSync()
        val bitmap = checkNotNull(instrumentation.uiAutomation.takeScreenshot())
        val directory = File(instrumentation.targetContext.filesDir, "screenshots").apply { mkdirs() }
        File(directory, "$name.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
    }
}
