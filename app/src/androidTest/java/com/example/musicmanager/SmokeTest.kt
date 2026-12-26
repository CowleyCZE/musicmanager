package com.example.musicmanager

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Rule
import org.junit.Test

/**
 * Kouřové testy (MUS-03): aplikace nastartuje s Hilt grafem a hlavní
 * obrazovka se zobrazí. Vyžadují zařízení/emulátor:
 * ./gradlew connectedDebugAndroidTest
 */
@HiltAndroidTest
class SmokeTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun mainScreenIsDisplayed() {
        hiltRule.inject()
        composeRule.onNodeWithText("Moje hudba").assertIsDisplayed()
        composeRule.onNodeWithText("Hledat").assertIsDisplayed()
    }
}
