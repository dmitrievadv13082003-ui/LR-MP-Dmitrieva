package com.example.artspaceapp

object ArtworkRepository {
    val artworks = listOf(
        Artwork(
            imageRes = R.drawable.artwork_mountains,
            titleRes = R.string.artwork_title_mountains,
            artistRes = R.string.artwork_artist_mountains,
            year = "1890"
        ),
        Artwork(
            imageRes = R.drawable.artwork_sunset,
            titleRes = R.string.artwork_title_sunset,
            artistRes = R.string.artwork_artist_sunset,
            year = "1908"
        ),
        Artwork(
            imageRes = R.drawable.artwork_city,
            titleRes = R.string.artwork_title_city,
            artistRes = R.string.artwork_artist_city,
            year = "1924"
        ),
        Artwork(
            imageRes = R.drawable.artwork_forest,
            titleRes = R.string.artwork_title_forest,
            artistRes = R.string.artwork_artist_forest,
            year = "1936"
        )
    )
}
