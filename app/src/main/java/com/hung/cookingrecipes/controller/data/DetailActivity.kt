package com.hung.cookingrecipes.controller.data

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.hung.cookingrecipes.R
import com.hung.cookingrecipes.controller.model.DetailModel
import com.hung.cookingrecipes.controller.model.Recipes

class DetailActivity : AppCompatActivity() {

    private val detailModel = DetailModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_activity)

        val recipesId = intent.getIntExtra("RECIPES_ID", -1)

        if (recipesId != -1){
            loadDetail(recipesId)
        }

    }

    private fun loadDetail(id: Int){
        detailModel.fetchDetail(id){recipes ->
            runOnUiThread {
                recipes?.let {
                    setupUI(recipes)
                }
            }
        }
    }

    fun setupUI(recipes : Recipes){
        val image = findViewById<ImageView>(R.id.imageRecipes)
        val txtName = findViewById<TextView>(R.id.textName)
        val txtRatting = findViewById<TextView>(R.id.textRatting)
        val txtReview = findViewById<TextView>(R.id.textReview)
        val txtCuisine = findViewById<TextView>(R.id.textCuisine)
        val txtDifficulty = findViewById<TextView>(R.id.textDifficulty)
        val txtMealType = findViewById<TextView>(R.id.textMealType)
        val txtIngredients = findViewById<TextView>(R.id.textIngredients)
        val txtInstructions = findViewById<TextView>(R.id.textInstructions)

        image.load(recipes.image){
            crossfade(true)
        }

        txtName.text = recipes.name
        txtRatting.text = "${recipes.rating}"
        txtReview.text = "( ${recipes.reviewCount} )"
        txtCuisine.text = recipes.cuisine
        txtDifficulty.text = recipes.difficulty
        txtMealType.text = recipes.mealType.joinToString(", ")
        txtIngredients.text = recipes.ingredients.joinToString("\n")
        txtInstructions.text = recipes.instructions.joinToString("\n")
    }
}