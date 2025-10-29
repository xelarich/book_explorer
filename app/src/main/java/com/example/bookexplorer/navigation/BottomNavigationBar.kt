package com.example.bookexplorer.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun BottomNavigationBar(navController: NavController) {
    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Accueil") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("favorites") },
            icon = {
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = "Favoris"
                )
            },
            label = { Text("Favoris") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("detail/${1}") },
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Detail") },
            label = { Text("Detail") }
        )
    }
}

