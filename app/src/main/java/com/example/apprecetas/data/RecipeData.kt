package com.example.apprecetas.data

import com.example.apprecetas.R  // ← IMPORTANTE: Importar R

data class Recipe(
    val id: Int,
    val name: String,
    val description: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val prepTime: String,
    val difficulty: String,
    val imageRes: Int  // ← ID del recurso de imagen
)

object RecipeData {
    val recipes = listOf(
        Recipe(
            id = 1,
            name = "Pastel de Chocolate",
            description = "Un delicioso pastel de chocolate con cobertura cremosa",
            ingredients = listOf("200g harina", "200g azúcar", "100g cacao", "3 huevos", "200ml leche"),
            instructions = listOf(
                "Mezclar los ingredientes secos",
                "Agregar los huevos y la leche",
                "Batir hasta obtener una mezcla homogénea",
                "Hornear a 180°C por 30 minutos"
            ),
            prepTime = "45 min",
            difficulty = "Media",
            imageRes = R.drawable.pastel_chocolate  // ← Usar R.drawable
        ),
        Recipe(
            id = 2,
            name = "Ensalada César",
            description = "Ensalada fresca con aderezo César y crutones",
            ingredients = listOf("Lechuga", "Pollo", "Crutones", "Queso parmesano", "Aderezo César"),
            instructions = listOf(
                "Lavar y cortar la lechuga",
                "Cocinar el pollo",
                "Mezclar todos los ingredientes",
                "Agregar aderezo al gusto"
            ),
            prepTime = "20 min",
            difficulty = "Fácil",
            imageRes = R.drawable.ensalada_cesar  // ← Usar R.drawable
        ),
        Recipe(
            id = 3,
            name = "Sopa de Tomate",
            description = "Sopa cremosa de tomate con albahaca",
            ingredients = listOf("Tomates", "Cebolla", "Ajo", "Caldo de verduras", "Crema de leche", "Albahaca"),
            instructions = listOf(
                "Sofreír cebolla y ajo",
                "Agregar tomates y caldo",
                "Cocinar por 20 minutos",
                "Licuar y agregar crema"
            ),
            prepTime = "30 min",
            difficulty = "Fácil",
            imageRes = R.drawable.sopa_tomate  // ← Usar R.drawable
        ),
        Recipe(
            id = 4,
            name = "Pizza Margherita",
            description = "Pizza italiana clásica con mozzarella y albahaca",
            ingredients = listOf("Masa para pizza", "Salsa de tomate", "Mozzarella", "Albahaca fresca", "Aceite de oliva"),
            instructions = listOf(
                "Extender la masa",
                "Agregar salsa de tomate",
                "Agregar mozzarella",
                "Hornear a 220°C por 15 minutos",
                "Decorar con albahaca"
            ),
            prepTime = "40 min",
            difficulty = "Media",
            imageRes = R.drawable.pizza_margherita  // ← Usar R.drawable
        ),
        Recipe(
            id = 5,
            name = "Tacos de Pescado",
            description = "Tacos con pescado crujiente y salsa fresca",
            ingredients = listOf("Pescado", "Tortillas de maíz", "Repollo", "Salsa de aguacate", "Limón"),
            instructions = listOf(
                "Cocinar el pescado",
                "Calentar las tortillas",
                "Armar los tacos",
                "Agregar salsa y limón"
            ),
            prepTime = "25 min",
            difficulty = "Media",
            imageRes = R.drawable.tacos_pescado  // ← Usar R.drawable
        )
    )

    fun getRecipeById(id: Int): Recipe? = recipes.find { it.id == id }
}