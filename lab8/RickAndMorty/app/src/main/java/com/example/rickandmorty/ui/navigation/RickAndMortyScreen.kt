package com.example.rickandmorty.ui.navigation

sealed class RickAndMortyScreen(val route: String) {
    data object Characters : RickAndMortyScreen("characters")
    data object CharacterDetails : RickAndMortyScreen("character/{characterId}") {
        const val ARGUMENT = "characterId"

        fun createRoute(characterId: Int): String = "character/$characterId"
    }
}
