package com.example.rickandmorty.data.repository

import com.example.rickandmorty.model.CharacterDetails
import com.example.rickandmorty.model.CharacterPage

interface RickAndMortyRepository {
    suspend fun getCharacters(page: Int): CharacterPage
    suspend fun getCharacterDetails(id: Int): CharacterDetails
}
