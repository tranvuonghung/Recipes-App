package com.hung.cookingrecipes.controller.model

data class RecipesResponse(
    val recipes: List<Recipes>,
    val total : Int,
    val skip: Int,
    val limit: Int
)
