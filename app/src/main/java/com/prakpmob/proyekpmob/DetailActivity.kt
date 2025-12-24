package com.prakpmob.proyekpmob

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val meal = intent.getSerializableExtra("EXTRA_MEAL") as? Meal

        if (meal != null) {
            findViewById<TextView>(R.id.tvTitleDetail).text = meal.strMeal
            findViewById<TextView>(R.id.tvInstructions).text = meal.strInstructions

            // Contoh menampilkan 2 bahan awal
            val bahan = "${meal.strIngredient1}: ${meal.strMeasure1}\n${meal.strIngredient2}: ${meal.strMeasure2}"
            findViewById<TextView>(R.id.tvIngredients).text = bahan

            Glide.with(this).load(meal.strMealThumb).into(findViewById<ImageView>(R.id.imgDetail))
        }
    }
}