package com.hung.cookingrecipes.controller.model

import android.util.Log
import com.hung.cookingrecipes.controller.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RecipesModel {

    fun fetchRecipes(callback: (RecipesResponse?) -> Unit){
        RetrofitClient.apiService.getRecipes().enqueue(object : Callback<RecipesResponse>{
            override fun onResponse(
                call: Call<RecipesResponse>,
                response: Response<RecipesResponse>
            ) {
                callback(response.body())
            }

            override fun onFailure(call: Call<RecipesResponse>, t: Throwable) {
                Log.e("API", "FAIL: ${t.message}")
                callback(null)
            }
        })
    }
}