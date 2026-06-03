package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.CityCategory
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MyCityViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        MyCityUiState(
            selectedCategory = CityCategory.Restaurants,
            selectedPlace = LocalPlacesDataProvider.placesFor(CityCategory.Restaurants).first()
        )
    )
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()

    fun selectCategory(category: CityCategory) {
        _uiState.update {
            it.copy(
                selectedCategory = category,
                selectedPlace = LocalPlacesDataProvider.placesFor(category).firstOrNull()
            )
        }
    }

    fun selectPlace(place: Place) {
        _uiState.update { it.copy(selectedCategory = place.category, selectedPlace = place) }
    }

    fun selectPlaceById(placeId: Int) {
        selectPlace(LocalPlacesDataProvider.placeById(placeId))
    }
}
