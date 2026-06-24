package com.example.apprecetas.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apprecetas.data.RecipeData
import com.example.apprecetas.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: RecipeViewModel,
    recipeId: Int
) {
    val selectedRecipe by viewModel.selectedRecipe.collectAsState()
    val allRecipes by viewModel.recipes.collectAsState()
    val recipe = selectedRecipe ?: allRecipes.find { it.id == recipeId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("📖 Detalle", fontSize = 20.sp, fontWeight = FontWeight.Medium)
                },
                navigationIcon = {
                    IconButton(onClick = { /* Volver */ }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        if (recipe == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("😅", fontSize = 48.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("Receta no encontrada", fontSize = 18.sp)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { /* Volver */ }) {
                        Text("Volver a la lista")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // ==================== IMAGEN PRINCIPAL ====================
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        // ✅ IMAGEN LOCAL
                        Image(
                            painter = painterResource(id = recipe.imageRes),
                            contentDescription = recipe.name,
                            modifier = Modifier.fillMaxSize()
                        )
                        // Badge de dificultad
                        Text(
                            text = getDifficultyIcon(recipe.difficulty),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(12.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // ==================== TÍTULO Y TIEMPO ====================
                item {
                    Column {
                        Text(
                            text = recipe.name,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            TagItem("⏱ ${recipe.prepTime}")
                            TagItem("👨‍🍳 ${recipe.difficulty}")
                            TagItem("📋 ${recipe.ingredients.size} ingredientes")
                        }
                    }
                }

                // ==================== DESCRIPCIÓN ====================
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("📝 Descripción", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text(recipe.description, fontSize = 16.sp)
                        }
                    }
                }

                // ==================== INGREDIENTES ====================
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("🥘 Ingredientes", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            recipe.ingredients.forEach { ingredient ->
                                Text(
                                    "• $ingredient",
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }
                        }
                    }
                }

                // ==================== INSTRUCCIONES ====================
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("👩‍🍳 Instrucciones", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            recipe.instructions.forEachIndexed { index, instruction ->
                                Text(
                                    "${index + 1}. $instruction",
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==================== COMPONENTES REUTILIZABLES ====================

@Composable
fun TagItem(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        modifier = Modifier
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 10.dp, vertical = 6.dp),
        color = MaterialTheme.colorScheme.onSecondaryContainer
    )
}

fun getDifficultyIcon(difficulty: String): String {
    return when (difficulty.lowercase()) {
        "fácil" -> "🟢 Fácil"
        "media" -> "🟡 Media"
        "difícil" -> "🔴 Difícil"
        else -> "⚪ $difficulty"
    }
}

// ==================== VISTA PREVIA ====================

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    MaterialTheme {
        @Suppress("VIEW_MODEL_CONSTRUCTOR_IN_COMPOSABLE")
        val viewModel = RecipeViewModel()
        DetailScreen(
            viewModel = viewModel,
            recipeId = 1
        )
    }
}