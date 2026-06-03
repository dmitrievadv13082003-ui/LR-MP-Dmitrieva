package com.example.artspaceapp

data class ArtSpaceUiState(
    val artworkIndex: Int = 0,
    val currentArtwork: Artwork = ArtworkRepository.artworks[artworkIndex]
)
