package com.example.artspaceapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ArtSpaceViewModel : ViewModel() {
    private val artworks = ArtworkRepository.artworks

    private val _uiState = MutableStateFlow(ArtSpaceUiState())
    val uiState: StateFlow<ArtSpaceUiState> = _uiState.asStateFlow()

    fun showPreviousArtwork() {
        val currentIndex = _uiState.value.artworkIndex
        val previousIndex = if (currentIndex == 0) artworks.lastIndex else currentIndex - 1
        updateArtwork(previousIndex)
    }

    fun showNextArtwork() {
        val currentIndex = _uiState.value.artworkIndex
        val nextIndex = if (currentIndex == artworks.lastIndex) 0 else currentIndex + 1
        updateArtwork(nextIndex)
    }

    private fun updateArtwork(index: Int) {
        _uiState.value = ArtSpaceUiState(
            artworkIndex = index,
            currentArtwork = artworks[index]
        )
    }
}
