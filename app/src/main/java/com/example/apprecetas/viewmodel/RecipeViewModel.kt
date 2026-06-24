package com.example.apprecetas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apprecetas.data.Recipe
import com.example.apprecetas.data.RecipeData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed class NavigationEvent {
    data class NavigateToDetail(val recipeId: Int) : NavigationEvent()
}

class RecipeViewModel : ViewModel() {

    private val _recipes = MutableStateFlow(RecipeData.recipes)
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private val _selectedRecipe = MutableStateFlow<Recipe?>(null)
    val selectedRecipe: StateFlow<Recipe?> = _selectedRecipe.asStateFlow()

    private val _navigationEvent = MutableStateFlow<NavigationEvent?>(null)
    val navigationEvent: StateFlow<NavigationEvent?> = _navigationEvent.asStateFlow()

    private val _uiMessage = MutableStateFlow<String?>(null)
    val uiMessage: StateFlow<String?> = _uiMessage.asStateFlow()

    fun selectRecipe(recipeId: Int) {
        viewModelScope.launch {
            val recipe = RecipeData.getRecipeById(recipeId)
            if (recipe != null) {
                _selectedRecipe.update { recipe }
                _navigationEvent.update { NavigationEvent.NavigateToDetail(recipeId) }
            } else {
                _uiMessage.update { "Receta no encontrada" }
            }
        }
    }

    fun clearNavigationEvent() {
        _navigationEvent.update { null }
    }

    fun clearUiMessage() {
        _uiMessage.update { null }
    }
}