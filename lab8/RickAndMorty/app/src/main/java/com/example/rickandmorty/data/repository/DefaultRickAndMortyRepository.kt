package com.example.rickandmorty.data.repository

import com.example.rickandmorty.data.network.CharacterDto
import com.example.rickandmorty.data.network.EpisodeDto
import com.example.rickandmorty.data.network.RickAndMortyApiService
import com.example.rickandmorty.model.CharacterDetails
import com.example.rickandmorty.model.CharacterPage
import com.example.rickandmorty.model.CharacterPreview
import com.example.rickandmorty.model.Episode
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class DefaultRickAndMortyRepository(
    private val apiService: RickAndMortyApiService
) : RickAndMortyRepository {

    override suspend fun getCharacters(page: Int): CharacterPage {
        val response = apiService.getCharacters(page)
        return CharacterPage(
            characters = response.results.map { it.toPreview() },
            nextPage = response.info.next?.extractPageNumber()
        )
    }

    override suspend fun getCharacterDetails(id: Int): CharacterDetails = coroutineScope {
        val character = apiService.getCharacter(id)
        val episodes = character.episode
            .map { url -> async { apiService.getEpisode(url).toEpisode() } }
            .awaitAll()
            .sortedBy { it.id }

        character.toDetails(episodes)
    }

    private fun CharacterDto.toPreview(): CharacterPreview = CharacterPreview(
        id = id,
        name = name,
        imageUrl = image,
        species = species.toRussianSpecies(),
        type = type,
        status = status.toRussianStatus()
    )

    private fun CharacterDto.toDetails(episodes: List<Episode>): CharacterDetails = CharacterDetails(
        id = id,
        name = name,
        status = status.toRussianStatus(),
        species = species.toRussianSpecies(),
        type = type,
        gender = gender.toRussianGender(),
        origin = origin.name.ifUnknownRussian(),
        location = location.name.ifUnknownRussian(),
        imageUrl = image,
        episodes = episodes
    )

    private fun EpisodeDto.toEpisode(): Episode = Episode(
        id = id,
        name = name,
        code = episode,
        airDate = airDate
    )

    private fun String.extractPageNumber(): Int? = substringAfter("page=", missingDelimiterValue = "")
        .substringBefore("&")
        .toIntOrNull()

    private fun String.toRussianStatus(): String = when (this.lowercase()) {
        "alive" -> "Жив"
        "dead" -> "Мёртв"
        else -> "Неизвестно"
    }

    private fun String.toRussianGender(): String = when (this.lowercase()) {
        "female" -> "Женский"
        "male" -> "Мужской"
        "genderless" -> "Бесполый"
        else -> "Неизвестно"
    }

    private fun String.toRussianSpecies(): String = when (this.lowercase()) {
        "human" -> "Человек"
        "alien" -> "Пришелец"
        "humanoid" -> "Гуманоид"
        "poopybutthole" -> "Пупипопер"
        "mythological creature" -> "Мифическое существо"
        "animal" -> "Животное"
        "robot" -> "Робот"
        "cronenberg" -> "Кроненберг"
        "disease" -> "Болезнь"
        else -> ifBlank { "Неизвестно" }
    }

    private fun String.ifUnknownRussian(): String = if (equals("unknown", ignoreCase = true) || isBlank()) {
        "Неизвестно"
    } else {
        this
    }
}
