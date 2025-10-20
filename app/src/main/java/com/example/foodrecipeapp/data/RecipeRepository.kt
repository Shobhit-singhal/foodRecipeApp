package com.example.foodrecipeapp.data

object RecipeRepository {
    val recipes = listOf(
        Recipe(
            id = 1,
            title = "Pasta Alfredo",
            description = "Creamy pasta with cheese sauce and herbs.",
            imageUrl = "https://picsum.photos/400/300?random=1"
        ),
        Recipe(
            id = 2,
            title = "Avocado Toast",
            description = "Crispy toast with smashed avocado and seasoning.",
            imageUrl = "https://picsum.photos/400/300?random=2"
        ),
        Recipe(
            id = 3,
            title = "Banana Pancakes",
            description = "Fluffy pancakes made with ripe bananas.",
            imageUrl = "https://picsum.photos/400/300?random=3"
        )
    )

    fun getRecipeById(id: Int) = recipes.find { it.id == id }
}
