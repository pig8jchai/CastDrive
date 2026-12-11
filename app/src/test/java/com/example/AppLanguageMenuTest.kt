package com.example

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [24], qualifiers = "en-w360dp-h800dp-mdpi", application = com.example.i18n.CastDriveApplication::class)
class AppLanguageMenuTest {
    @get:Rule val screen = createAndroidComposeRule<MainActivity>()

    @Test fun selectTaiwaneseChineseFromHome() {
        screen.onNodeWithContentDescription("Language").performClick()
        screen.onNodeWithText("繁體中文").performClick()
        screen.onNodeWithContentDescription("語言").assertExists()
        screen.onNodeWithContentDescription("語言").performClick()
        screen.onNodeWithText("简体中文").performClick()
        screen.onNodeWithContentDescription("语言").assertExists()
    }

    @Test
    @Config(sdk = [34], qualifiers = "zh-rTW-w360dp-h800dp-mdpi")
    @GraphicsMode(GraphicsMode.Mode.NATIVE)
    fun taiwanHomeScreen() {
        screen.onNodeWithContentDescription("語言").assertExists()
        screen.onRoot().captureRoboImage(filePath = "build/cn-screenshots/internal-zh-TW-home.png")
    }
}
