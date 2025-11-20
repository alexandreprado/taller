package com.ducatti.rickandmortydemo

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.ducatti.rickandmortydemo.ui.LoginScreen
import com.ducatti.rickandmortydemo.ui.LoginScreenRoute
import com.ducatti.rickandmortydemo.ui.WelcomeScreen
import com.ducatti.rickandmortydemo.ui.WelcomeScreenRoute
import com.ducatti.rickandmortydemo.ui.characters.CharactersScreen
import com.ducatti.rickandmortydemo.ui.characters.CharactersScreenRoute

fun NavGraphBuilder.navGraph(navController: NavController) {
    composable(LoginScreenRoute) {
        LoginScreen(navController)
    }
    composable(WelcomeScreenRoute) {
        WelcomeScreen()
    }
    composable(CharactersScreenRoute) {
        CharactersScreen()
    }
}
