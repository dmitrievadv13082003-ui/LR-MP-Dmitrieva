package com.example.rickandmorty.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.repository.RickAndMortyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class CharactersViewModel(
    private val repository: RickAndMortyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharactersUiState(isLoading = true))
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()

    init {
        reloadCharacters()
    }

    fun reloadCharacters() {
        viewModelScope.launch {
            _uiState.value = CharactersUiState(isLoading = true)
            loadPage(page = 1, append = false)
        }
    }

    fun loadNextPage() {
        val state = _uiState.value
        val nextPage = state.nextPage ?: return
        if (!state.canLoadMore) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingMore = true, errorMessage = null) }
            loadPage(page = nextPage, append = true)
        }
    }

    private suspend fun loadPage(page: Int, append: Boolean) {
        try {
            val result = repository.getCharacters(page)
            _uiState.update { currentState ->
                currentState.copy(
                    characters = if (append) currentState.characters + result.characters else result.characters,
                    isLoading = false,
                    isLoadingMore = false,
                    nextPage = result.nextPage,
                    errorMessage = null
                )
            }
        } catch (exception: IOException) {
            showError(append, "Нет подключения к интернету")
        } catch (exception: HttpException) {
            showError(append, "Сервер Rick and Morty API вернул ошибку")
        } catch (exception: Exception) {
            showError(append, "Не удалось загрузить персонажей")
        }
    }

    private fun showError(append: Boolean, message: String) {
        _uiState.update { currentState ->
            currentState.copy(
                isLoading = false,
                isLoadingMore = false,
                errorMessage = if (append) "$message. Повторите прокрутку ниже." else message
            )
        }
    }

    class Factory(
        private val repository: RickAndMortyRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CharactersViewModel::class.java)) {
                return CharactersViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
