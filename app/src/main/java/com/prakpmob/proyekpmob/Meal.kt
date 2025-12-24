package com.prakpmob.proyekpmob

import java.io.Serializable

data class Meal(
    val idMeal: String,
    val strMeal: String,
    val strMealThumb: String,
    val strInstructions: String,
    val strIngredient1: String?,
    val strIngredient2: String?,
    val strMeasure1: String?,
    val strMeasure2: String?
) : Serializable // Pindahkan ke sini, tepat di luar tanda kurung tutup
