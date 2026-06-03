package com.example.rickandmorty.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rickandmorty.RickAndMortyApplication
import com.example.rickandmorty.ui.characters.CharactersScreen
import com.example.rickandmorty.ui.characters.CharactersViewModel
import com.example.rickandmorty.ui.details.CharacterDetailsScreen
import com.example.rickandmorty.ui.details.CharacterDetailsViewModel

@Composable
fun RickAndMortyApp() {
    val navController = rememberNavController()
    val application = LocalContext.current.applicationContext as RickAndMortyApplication
    val repository = application.container.rickAndMortyRepository

    NavHost(
        navController = navController,
        startDestination = RickAndMortyScreen.Characters.route
    ) {
        composable(route = RickAndMortyScreen.Characters.route) {
            val viewModel: CharactersViewModel = viewModel(
                factory = CharactersViewModel.Factory(repository)
            )
            CharactersScreen(
                viewModel = viewModel,
                onCharacterClick = { characterId ->
                    navController.navigate(RickAndMortyScreen.CharacterDetails.createRoute(characterId))
                }
            )
        }

        composable(
            route = RickAndMortyScreen.CharacterDetails.route,
            arguments = listOf(
                navArgument(RickAndMortyScreen.CharacterDetails.ARGUMENT) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val characterId = backStackEntry.arguments?.getInt(
                RickAndMortyScreen.CharacterDetails.ARGUMENT
            ) ?: return@composable
            val viewModel: CharacterDetailsViewModel = viewModel(
                key = "character-$characterId",
                factory = CharacterDetailsViewModel.Factory(characterId, repository)
            )
            CharacterDetailsScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
