package com.example.mycity.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Place(
    val id: Int,
    val category: CityCategory,
    @StringRes val nameRes: Int,
    @StringRes val shortDescriptionRes: Int,
    @StringRes val descriptionRes: Int,
    @StringRes val addressRes: Int,
    @DrawableRes val imageRes: Int
)
