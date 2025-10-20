package com.example.foodrecipeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foodrecipeapp.data.RecipeRepository
import com.example.foodrecipeapp.ui.components.RecipeItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeListScreen(onRecipeClick: (Int) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Food Recipes") })
        }
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(RecipeRepository.recipes) { recipe ->
                RecipeItem(recipe = recipe) { onRecipeClick(recipe.id) }
            }
        }
    }
}
