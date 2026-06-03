package com.example.rickandmorty.model

data class CharacterPreview(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val species: String,
    val type: String,
    val status: String
) {
    val readableType: String
        get() = if (type.isBlank()) species else "$species • $type"
}

data class CharacterDetails(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: String,
    val location: String,
    val imageUrl: String,
    val episodes: List<Episode>
) {
    val readableType: String
        get() = if (type.isBlank()) species else "$species • $type"
}

data class Episode(
    val id: Int,
    val name: String,
    val code: String,
    val airDate: String
)

data class CharacterPage(
    val characters: List<CharacterPreview>,
    val nextPage: Int?
)
