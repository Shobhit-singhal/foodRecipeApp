package com.example.foodrecipeapp.model

data class Recipe(
    val id: Int,
    val name: String,
    val description: String,
    val imageUrl: String
)

val sampleRecipes = listOf(
    Recipe(
        id = 1,
        name = "Spaghetti Carbonara",
        description = "Classic Italian pasta made with eggs, cheese, pancetta, and pepper.",
        imageUrl = "https://images.unsplash.com/photo-1603133872878-684f1bfc0d69"
    ),
    Recipe(
        id = 2,
        name = "Avocado Toast",
        description = "Crispy bread topped with smashed avocado, lime, and chili flakes.",
        imageUrl = "https://images.unsplash.com/photo-1559628233-891dd9220d7e"
    ),
    Recipe(
        id = 3,
        name = "Grilled Chicken Salad",
        description = "Fresh greens with grilled chicken, tomatoes, and vinaigrette.",
        imageUrl = "https://images.unsplash.com/photo-1556911220-e15b29be8c7d"
    )
)
