package com.dmt.dashcam

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.dmt.dashcam.ui.theme.DashcamTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CameraScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun cameraOffView_displaysDashcamStandby_whenPermissionsGranted() {
        composeTestRule.setContent {
            DashcamTheme {
                CameraOffView(hasPermissions = true)
            }
        }

        composeTestRule.onNodeWithText("Dashcam Standby").assertIsDisplayed()
        composeTestRule.onNodeWithText("Camera is off. Tap 'Turn On Camera' below to start live preview.").assertIsDisplayed()
    }

    @Test
    fun cameraOffView_displaysPermissionsRequired_whenPermissionsNotGranted() {
        composeTestRule.setContent {
            DashcamTheme {
                CameraOffView(hasPermissions = false)
            }
        }

        composeTestRule.onNodeWithText("Permissions Required").assertIsDisplayed()
        composeTestRule.onNodeWithText("Camera and Audio permissions are required to use the dashcam.").assertIsDisplayed()
    }
}
