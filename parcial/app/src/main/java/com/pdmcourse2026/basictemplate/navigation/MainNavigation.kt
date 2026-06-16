package com.pdmcourse2026.basictemplate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.pdmcourse2026.basictemplate.screens.home.HomeScreen
import com.pdmcourse2026.basictemplate.screens.questions.QuestionsScreen
import com.pdmcourse2026.basictemplate.screens.resultados.ResultadoScreen

@Composable
fun MainNavigation() {
    val backStack = rememberNavBackStack(Routes.Questions)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Routes.Questions> {
                QuestionsScreen(
                    navigateToHome = { questionId -> backStack.add(Routes.Home(questionId)) }
                )
            }
            entry<Routes.Home> { homeRoute ->
                HomeScreen(
                    questionId = homeRoute.questionId,
                    navigateToResultado = { backStack.add(Routes.Resultados(homeRoute.questionId)) }
                )
            }
            entry<Routes.Resultados> { resultRoute ->
                ResultadoScreen(
                    questionId = resultRoute.questionId,
                    navigateBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}