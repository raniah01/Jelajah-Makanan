package com.app.jelajahmakanan.v1.data

import com.app.jelajahmakanan.v1.R
import com.app.jelajahmakanan.v1.model.FoodItem

object FoodRepository {

    fun getFoods(): List<FoodItem> {
        return listOf(

            FoodItem(
                id = 1,
                name = "Nasi Goreng Seafood",
                restaurant = "Dapur Kekinian",
                price = 35000,
                rating = 4.6,
                description = "Nasi goreng seafood dengan udang, cumi, dan bumbu khas yang gurih.",
                imageResId = R.drawable.food_1
            ),

            FoodItem(
                id = 2,
                name = "Mie Kari Chicken Katsu",
                restaurant = "Noodle Nikmat",
                price = 45000,
                rating = 4.7,
                description = "Mie kari hangat dengan chicken katsu crispy dan kuah kari yang kaya rasa.",
                imageResId = R.drawable.food_2
            ),

            FoodItem(
                id = 3,
                name = "Nasi Ayam Bakar",
                restaurant = "Rasa Nusantara",
                price = 25000,
                rating = 4.9,
                description = "Ayam bakar dengan bumbu rempah khas disajikan dengan nasi hangat.",
                imageResId = R.drawable.food_3
            )

        )
    }

    fun getFoodById(id: Int): FoodItem? {
        return getFoods().find { it.id == id }
    }
}