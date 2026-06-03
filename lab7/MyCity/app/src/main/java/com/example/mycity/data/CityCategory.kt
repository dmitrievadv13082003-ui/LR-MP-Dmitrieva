package com.example.mycity.data

import androidx.annotation.StringRes
import com.example.mycity.R

enum class CityCategory(@StringRes val titleRes: Int, @StringRes val descriptionRes: Int) {
    Restaurants(R.string.category_restaurants, R.string.category_restaurants_description),
    Parks(R.string.category_parks, R.string.category_parks_description),
    Coffee(R.string.category_coffee, R.string.category_coffee_description),
    Cinemas(R.string.category_cinemas, R.string.category_cinemas_description),
    Malls(R.string.category_malls, R.string.category_malls_description)
}
