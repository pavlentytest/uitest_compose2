package com.example.myapplication

import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class MyUiTest {

    @get:Rule
    val testcompose = createComposeRule()

    @Test
    fun test_1() {
        testcompose.setContent {
            Greeting("Ivan")
        }
        testcompose
            .onNodeWithText("Hello Ivan!")
            .assertExists()
    }

    @Test
    fun test_2() {
        testcompose.setContent {
            Greeting("")
        }
        testcompose.onNodeWithTag("label").assertExists()
        testcompose.onNodeWithTag("button").run {
            assertExists()
            performClick()
        }
        testcompose.onNodeWithTag("label").assertTextContains("true")
    }
}