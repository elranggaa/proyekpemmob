package com.prakpmob.proyekpmob

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query // PASTIKAN IMPORTNYA retrofit2.http.Query

interface MealApi {
    @GET("search.php")
    fun searchMeals(@Query("s") query: String): Call<MealResponse>

    companion object {
        const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"
    }
}