package com.example.rickandmorty.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.repository.RickAndMortyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class CharacterDetailsViewModel(
    private val characterId: Int,
    private val repository: RickAndMortyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharacterDetailsUiState>(CharacterDetailsUiState.Loading)
    val uiState: StateFlow<CharacterDetailsUiState> = _uiState.asStateFlow()

    init {
        loadCharacter()
    }

    fun loadCharacter() {
        viewModelScope.launch {
            _uiState.value = CharacterDetailsUiState.Loading
            try {
                _uiState.value = CharacterDetailsUiState.Success(
                    repository.getCharacterDetails(characterId)
                )
            } catch (exception: IOException) {
                _uiState.value = CharacterDetailsUiState.Error("Нет подключения к интернету")
            } catch (exception: HttpException) {
                _uiState.value = CharacterDetailsUiState.Error("Персонаж не найден")
            } catch (exception: Exception) {
                _uiState.value = CharacterDetailsUiState.Error("Не удалось загрузить персонажа")
            }
        }
    }

    class Factory(
        private val characterId: Int,
        private val repository: RickAndMortyRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CharacterDetailsViewModel::class.java)) {
                return CharacterDetailsViewModel(characterId, repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
