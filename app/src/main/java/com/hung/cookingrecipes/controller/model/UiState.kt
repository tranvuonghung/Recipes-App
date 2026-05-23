package com.hung.cookingrecipes.controller.model

sealed class UiState {
    object Loading: UiState()
    data class Success(val data: List<Recipes>) : UiState()
    data class Empty(val message: String) : UiState()
    data class Error(val message: String) : UiState()
}