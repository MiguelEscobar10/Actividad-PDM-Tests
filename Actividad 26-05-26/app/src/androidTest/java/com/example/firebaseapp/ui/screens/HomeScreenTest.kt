package com.example.firebaseapp.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

/**
 * Tests de UI para la pantalla Home (HomeScreen).
 *
 * Utilizan createComposeRule para renderizar el composable de forma
 * aislada sin necesidad de lanzar la Activity completa. Se prueba
 * que HomeScreen muestre correctamente los datos del usuario
 * autenticado y que el botón de cerrar sesión funcione adecuadamente.
 */
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    /**
     * Comprueba que la información del usuario se muestre en pantalla.
     */
    @Test
    fun homeScreen_displaysUserInformation() {
        composeTestRule.setContent {
            HomeScreen(
                userEmail = "test@test.com",
                onLogout = {}
            )
        }

        composeTestRule.onNodeWithText("Bienvenido").assertIsDisplayed()
        composeTestRule.onNodeWithText("test@test.com").assertIsDisplayed()
        composeTestRule.onNodeWithText("Has iniciado sesion correctamente").assertIsDisplayed()
    }

    /**
     * Comprueba que el botón de cerrar sesión ejecute su acción.
     */
    @Test
    fun logoutButton_callsOnLogout() {
        var logoutClicked = false

        composeTestRule.setContent {
            HomeScreen(
                userEmail = "test@test.com",
                onLogout = {
                    logoutClicked = true
                }
            )
        }

        composeTestRule.onNodeWithText("Cerrar Sesion").performClick()

        assertTrue(logoutClicked)
    }
}