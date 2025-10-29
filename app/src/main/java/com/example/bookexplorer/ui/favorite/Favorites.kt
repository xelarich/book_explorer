package com.example.bookexplorer.ui.favorite

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import org.koin.androidx.compose.koinViewModel

@Composable
fun FavoritesScreen(navController: NavController,
                    favoriteViewModel: FavoriteViewModel = koinViewModel()
) {

    Text("Pas encores de favoris")
}