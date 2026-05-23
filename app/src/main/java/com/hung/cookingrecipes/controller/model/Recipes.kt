package com.hung.cookingrecipes.controller.model

data class Recipes(
    val id: Int,
    val name: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val image: String,
    val cookTimeMinutes: Int,
    val difficulty: String,
    val cuisine: String,
    val caloriesPerServing: Int,
    val tags: List<String>,
    val rating: Double,
    val reviewCount: Int,
    val mealType: List<String>
)
