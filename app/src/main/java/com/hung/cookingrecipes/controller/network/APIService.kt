package com.hung.cookingrecipes.controller.network

import com.hung.cookingrecipes.controller.model.Recipes
import com.hung.cookingrecipes.controller.model.RecipesResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface APIService {
    @GET("recipes")
    fun getRecipes(): Call<RecipesResponse>

    @GET("recipes/{id}")
    fun getDetail(@Path ("id") id : Int): Call<Recipes>

    @GET("recipes")
    suspend fun getSearch(): RecipesResponse

    @GET("recipes/search")
    suspend fun searchRecipes(
        @Query("q")query: String
    ) : RecipesResponse
}