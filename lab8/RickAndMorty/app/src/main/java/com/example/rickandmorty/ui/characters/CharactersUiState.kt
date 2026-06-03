package com.example.rickandmorty.ui.characters

import com.example.rickandmorty.model.CharacterPreview

data class CharactersUiState(
    val characters: List<CharacterPreview> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val nextPage: Int? = 1,
    val errorMessage: String? = null
) {
    val isEmptyLoading: Boolean
        get() = isLoading && characters.isEmpty()

    val canLoadMore: Boolean
        get() = nextPage != null && !isLoading && !isLoadingMore
}
