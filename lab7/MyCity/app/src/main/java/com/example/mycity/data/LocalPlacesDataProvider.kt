package com.example.mycity.data

import com.example.mycity.R

object LocalPlacesDataProvider {
    val categories: List<CityCategory> = CityCategory.entries

    val places: List<Place> = listOf(
        Place(
            id = 1,
            category = CityCategory.Restaurants,
            nameRes = R.string.place_restaurants_1_name,
            shortDescriptionRes = R.string.place_restaurants_1_short,
            descriptionRes = R.string.place_restaurants_1_description,
            addressRes = R.string.place_restaurants_1_address,
            imageRes = R.drawable.place_restaurants_1
        ),
        Place(
            id = 2,
            category = CityCategory.Restaurants,
            nameRes = R.string.place_restaurants_2_name,
            shortDescriptionRes = R.string.place_restaurants_2_short,
            descriptionRes = R.string.place_restaurants_2_description,
            addressRes = R.string.place_restaurants_2_address,
            imageRes = R.drawable.place_restaurants_2
        ),
        Place(
            id = 3,
            category = CityCategory.Restaurants,
            nameRes = R.string.place_restaurants_3_name,
            shortDescriptionRes = R.string.place_restaurants_3_short,
            descriptionRes = R.string.place_restaurants_3_description,
            addressRes = R.string.place_restaurants_3_address,
            imageRes = R.drawable.place_restaurants_3
        ),
        Place(
            id = 4,
            category = CityCategory.Restaurants,
            nameRes = R.string.place_restaurants_4_name,
            shortDescriptionRes = R.string.place_restaurants_4_short,
            descriptionRes = R.string.place_restaurants_4_description,
            addressRes = R.string.place_restaurants_4_address,
            imageRes = R.drawable.place_restaurants_4
        ),
        Place(
            id = 5,
            category = CityCategory.Restaurants,
            nameRes = R.string.place_restaurants_5_name,
            shortDescriptionRes = R.string.place_restaurants_5_short,
            descriptionRes = R.string.place_restaurants_5_description,
            addressRes = R.string.place_restaurants_5_address,
            imageRes = R.drawable.place_restaurants_5
        ),
        Place(
            id = 6,
            category = CityCategory.Parks,
            nameRes = R.string.place_parks_1_name,
            shortDescriptionRes = R.string.place_parks_1_short,
            descriptionRes = R.string.place_parks_1_description,
            addressRes = R.string.place_parks_1_address,
            imageRes = R.drawable.place_parks_1
        ),
        Place(
            id = 7,
            category = CityCategory.Parks,
            nameRes = R.string.place_parks_2_name,
            shortDescriptionRes = R.string.place_parks_2_short,
            descriptionRes = R.string.place_parks_2_description,
            addressRes = R.string.place_parks_2_address,
            imageRes = R.drawable.place_parks_2
        ),
        Place(
            id = 8,
            category = CityCategory.Parks,
            nameRes = R.string.place_parks_3_name,
            shortDescriptionRes = R.string.place_parks_3_short,
            descriptionRes = R.string.place_parks_3_description,
            addressRes = R.string.place_parks_3_address,
            imageRes = R.drawable.place_parks_3
        ),
        Place(
            id = 9,
            category = CityCategory.Parks,
            nameRes = R.string.place_parks_4_name,
            shortDescriptionRes = R.string.place_parks_4_short,
            descriptionRes = R.string.place_parks_4_description,
            addressRes = R.string.place_parks_4_address,
            imageRes = R.drawable.place_parks_4
        ),
        Place(
            id = 10,
            category = CityCategory.Parks,
            nameRes = R.string.place_parks_5_name,
            shortDescriptionRes = R.string.place_parks_5_short,
            descriptionRes = R.string.place_parks_5_description,
            addressRes = R.string.place_parks_5_address,
            imageRes = R.drawable.place_parks_5
        ),
        Place(
            id = 11,
            category = CityCategory.Coffee,
            nameRes = R.string.place_coffee_1_name,
            shortDescriptionRes = R.string.place_coffee_1_short,
            descriptionRes = R.string.place_coffee_1_description,
            addressRes = R.string.place_coffee_1_address,
            imageRes = R.drawable.place_coffee_1
        ),
        Place(
            id = 12,
            category = CityCategory.Coffee,
            nameRes = R.string.place_coffee_2_name,
            shortDescriptionRes = R.string.place_coffee_2_short,
            descriptionRes = R.string.place_coffee_2_description,
            addressRes = R.string.place_coffee_2_address,
            imageRes = R.drawable.place_coffee_2
        ),
        Place(
            id = 13,
            category = CityCategory.Coffee,
            nameRes = R.string.place_coffee_3_name,
            shortDescriptionRes = R.string.place_coffee_3_short,
            descriptionRes = R.string.place_coffee_3_description,
            addressRes = R.string.place_coffee_3_address,
            imageRes = R.drawable.place_coffee_3
        ),
        Place(
            id = 14,
            category = CityCategory.Coffee,
            nameRes = R.string.place_coffee_4_name,
            shortDescriptionRes = R.string.place_coffee_4_short,
            descriptionRes = R.string.place_coffee_4_description,
            addressRes = R.string.place_coffee_4_address,
            imageRes = R.drawable.place_coffee_4
        ),
        Place(
            id = 15,
            category = CityCategory.Coffee,
            nameRes = R.string.place_coffee_5_name,
            shortDescriptionRes = R.string.place_coffee_5_short,
            descriptionRes = R.string.place_coffee_5_description,
            addressRes = R.string.place_coffee_5_address,
            imageRes = R.drawable.place_coffee_5
        ),
        Place(
            id = 16,
            category = CityCategory.Cinemas,
            nameRes = R.string.place_cinemas_1_name,
            shortDescriptionRes = R.string.place_cinemas_1_short,
            descriptionRes = R.string.place_cinemas_1_description,
            addressRes = R.string.place_cinemas_1_address,
            imageRes = R.drawable.place_cinemas_1
        ),
        Place(
            id = 17,
            category = CityCategory.Cinemas,
            nameRes = R.string.place_cinemas_2_name,
            shortDescriptionRes = R.string.place_cinemas_2_short,
            descriptionRes = R.string.place_cinemas_2_description,
            addressRes = R.string.place_cinemas_2_address,
            imageRes = R.drawable.place_cinemas_2
        ),
        Place(
            id = 18,
            category = CityCategory.Cinemas,
            nameRes = R.string.place_cinemas_3_name,
            shortDescriptionRes = R.string.place_cinemas_3_short,
            descriptionRes = R.string.place_cinemas_3_description,
            addressRes = R.string.place_cinemas_3_address,
            imageRes = R.drawable.place_cinemas_3
        ),
        Place(
            id = 19,
            category = CityCategory.Cinemas,
            nameRes = R.string.place_cinemas_4_name,
            shortDescriptionRes = R.string.place_cinemas_4_short,
            descriptionRes = R.string.place_cinemas_4_description,
            addressRes = R.string.place_cinemas_4_address,
            imageRes = R.drawable.place_cinemas_4
        ),
        Place(
            id = 20,
            category = CityCategory.Cinemas,
            nameRes = R.string.place_cinemas_5_name,
            shortDescriptionRes = R.string.place_cinemas_5_short,
            descriptionRes = R.string.place_cinemas_5_description,
            addressRes = R.string.place_cinemas_5_address,
            imageRes = R.drawable.place_cinemas_5
        ),
        Place(
            id = 21,
            category = CityCategory.Malls,
            nameRes = R.string.place_malls_1_name,
            shortDescriptionRes = R.string.place_malls_1_short,
            descriptionRes = R.string.place_malls_1_description,
            addressRes = R.string.place_malls_1_address,
            imageRes = R.drawable.place_malls_1
        ),
        Place(
            id = 22,
            category = CityCategory.Malls,
            nameRes = R.string.place_malls_2_name,
            shortDescriptionRes = R.string.place_malls_2_short,
            descriptionRes = R.string.place_malls_2_description,
            addressRes = R.string.place_malls_2_address,
            imageRes = R.drawable.place_malls_2
        ),
        Place(
            id = 23,
            category = CityCategory.Malls,
            nameRes = R.string.place_malls_3_name,
            shortDescriptionRes = R.string.place_malls_3_short,
            descriptionRes = R.string.place_malls_3_description,
            addressRes = R.string.place_malls_3_address,
            imageRes = R.drawable.place_malls_3
        ),
        Place(
            id = 24,
            category = CityCategory.Malls,
            nameRes = R.string.place_malls_4_name,
            shortDescriptionRes = R.string.place_malls_4_short,
            descriptionRes = R.string.place_malls_4_description,
            addressRes = R.string.place_malls_4_address,
            imageRes = R.drawable.place_malls_4
        ),
        Place(
            id = 25,
            category = CityCategory.Malls,
            nameRes = R.string.place_malls_5_name,
            shortDescriptionRes = R.string.place_malls_5_short,
            descriptionRes = R.string.place_malls_5_description,
            addressRes = R.string.place_malls_5_address,
            imageRes = R.drawable.place_malls_5
        )
    )

    fun placesFor(category: CityCategory): List<Place> =
        places.filter { it.category == category }

    fun placeById(id: Int): Place =
        places.first { it.id == id }
}
