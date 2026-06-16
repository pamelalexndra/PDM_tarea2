package com.pdmcourse2026.basictemplate.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes : NavKey {

    @Serializable
    data object Questions : Routes()

    @Serializable
    data class Home(val questionId: Int) : Routes()

    @Serializable
    data class Resultados(val questionId: Int) : Routes()
}