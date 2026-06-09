package com.example.calculadorapruebas

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class PantallaCalculadoraTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun verificarSumaDecimal() {
        composeTestRule.setContent { PantallaCalculadora() }

        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText(".").performClick()
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("2").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("12.5")
    }

    @Test
    fun verificarPorcentaje() {
        composeTestRule.setContent { PantallaCalculadora() }

        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("%").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("0.5")
    }

    @Test
    fun verificarCambioSigno() {
        composeTestRule.setContent { PantallaCalculadora() }

        composeTestRule.onNodeWithText("9").performClick()
        composeTestRule.onNodeWithText("+/-").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("-9")
    }

    @Test
    fun verificarLimpiar() {
        composeTestRule.setContent { PantallaCalculadora() }

        composeTestRule.onNodeWithText("9").performClick()
        composeTestRule.onNodeWithText("C").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("0")
    }

    @Test
    fun verificarEncadenamiento() {
        composeTestRule.setContent { PantallaCalculadora() }

        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("*").performClick() // Debería dar 8 intermedio
        composeTestRule.onNodeWithText("2").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("16")
    }
}
