package com.hung.cookingrecipes.controller.data

import com.hung.cookingrecipes.controller.model.UiState
import com.hung.cookingrecipes.controller.network.APIService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SearchController(
    private val apiService: APIService
) {

    fun getSearch(onResult: (UiState) -> Unit) {

        onResult(UiState.Loading)

        CoroutineScope(Dispatchers.IO).launch {

            try {

                val response = apiService.getSearch()

                val recipes = response.recipes

                withContext(Dispatchers.Main) {

                    if (recipes.isEmpty()) {
                        onResult(UiState.Empty("Không có dữ liệu"))
                    } else {
                        onResult(UiState.Success(recipes))
                    }
                }

            } catch (e: Exception) {

                withContext(Dispatchers.Main) {
                    onResult(UiState.Error(e.message ?: "Lỗi tải dữ liệu"))
                }
            }
        }
    }

    fun searchRecipes(query: String, onResult: (UiState) -> Unit){
        onResult(UiState.Loading)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = if (query.isBlank()){
                    apiService.getSearch()
                }else{
                    apiService.searchRecipes(query)
                }

                val recipes = response.recipes

                withContext(Dispatchers.Main) {
                    if (recipes.isEmpty()) {
                        onResult(UiState.Empty("Không tìm thấy công thức"))
                    } else {
                        onResult(UiState.Success(recipes))
                    }
                }
            }catch (e: Exception){
                withContext(Dispatchers.Main) {
                    onResult(UiState.Error(e.message ?: "Lỗi tìm kiếm"))
                }
            }
        }
    }
}