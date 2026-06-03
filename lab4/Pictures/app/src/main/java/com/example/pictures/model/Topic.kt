package com.example.pictures.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * Модель одной темы: название, количество курсов и изображение.
 */
data class Topic(
    @StringRes val nameResourceId: Int,
    val availableCourses: Int,
    @DrawableRes val imageResourceId: Int
)
