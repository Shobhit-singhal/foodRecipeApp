package com.example.foodrecipeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import com.example.foodrecipeapp.ui.RecipeDetailScreen
import com.example.foodrecipeapp.ui.RecipeListScreen
import com.example.foodrecipeapp.ui.theme.FoodRecipeAppTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.compose.rememberNavController



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodRecipesApp()
        }
    }
}

@Composable
fun FoodRecipesApp() {
    FoodRecipeAppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "list") {
                composable("list") {
                    RecipeListScreen(onRecipeClick = { id ->
                        navController.navigate("detail/$id")
                    })
                }
                composable(
                    route = "detail/{recipeId}",
                    arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getInt("recipeId") ?: 0
                    RecipeDetailScreen(recipeId = id, onBack = { navController.popBackStack() })
                }
            }
        }
    }
}
