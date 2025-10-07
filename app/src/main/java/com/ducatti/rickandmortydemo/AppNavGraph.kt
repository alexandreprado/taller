package com.ducatti.rickandmortydemo

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.ducatti.rickandmortydemo.ui.characters.CharactersScreen
import com.ducatti.rickandmortydemo.ui.characters.CharactersScreenRoute

fun NavGraphBuilder.navGraph() {
    composable(CharactersScreenRoute) {
        CharactersScreen()
    }
}
