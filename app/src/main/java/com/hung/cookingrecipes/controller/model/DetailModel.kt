package com.hung.cookingrecipes.controller.model

import com.hung.cookingrecipes.controller.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class DetailModel {
    fun fetchDetail(id: Int, callback: (Recipes?) -> Unit){
        RetrofitClient.apiService.getDetail(id).enqueue(object : Callback<Recipes>{
            override fun onResponse(call: Call<Recipes?>, response: Response<Recipes?>) {
                callback(response.body())
            }

            override fun onFailure(call: Call<Recipes?>, t: Throwable) {
                callback(null)
            }
        })
    }
}