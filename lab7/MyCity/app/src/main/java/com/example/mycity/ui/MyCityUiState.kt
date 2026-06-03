package com.example.mycity.ui

import com.example.mycity.data.CityCategory
import com.example.mycity.data.Place

data class MyCityUiState(
    val selectedCategory: CityCategory = CityCategory.Restaurants,
    val selectedPlace: Place? = null
)
