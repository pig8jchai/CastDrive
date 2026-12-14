package com.example

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.assertIsDisplayed
import org.junit.Assert.assertEquals
import com.example.model.*
import com.example.ui.components.AppHeader

import com.example.ui.screens.SenderScreen
import com.example.ui.theme.MyApplicationTheme
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "zh-rCN-w360dp-h800dp-mdpi", application = com.example.i18n.CastDriveApplication::class)
class ChineseUiScreenshotTest {
    @get:Rule val rule = createComposeRule()
    private fun capture(name: String) {
        rule.setContent {
            MyApplicationTheme {
                Column(Modifier.fillMaxSize()) {
                    AppHeader(null, {})
                    SenderScreen(false, null, emptyList(), QualityPreset.ULTRA_FAST, StreamStats(), {}, {}, {}, { _, _ -> })
                }
            }
        }
        rule.onNodeWithTag("app_version_label").assertIsDisplayed().assertTextEquals(BuildConfig.VERSION_NAME)
        val header = rule.onNodeWithTag("castdrive_header").fetchSemanticsNode().boundsInRoot
        val language = rule.onNodeWithTag("language_menu_button").fetchSemanticsNode().boundsInRoot
        val refresh = rule.onNodeWithTag("refresh_network_button").fetchSemanticsNode().boundsInRoot
        // The portrait and landscape screenshot configurations both use mdpi.
        assertEquals(2f, refresh.left - language.right, 1f)
        assertEquals(16f, header.right - refresh.right, 1f)
        assertEquals(48f, language.width, 1f)
        assertEquals(48f, refresh.width, 1f)
        rule.onRoot().captureRoboImage(filePath = "build/cn-screenshots/$name.png")
    }
    @Test fun portrait() { capture("sender-portrait") }
    @Test @Config(qualifiers = "zh-rCN-w800dp-h480dp-land-mdpi")
    fun landscape() { capture("sender-landscape") }
}
