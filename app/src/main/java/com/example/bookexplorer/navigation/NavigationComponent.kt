package com.example.bookexplorer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bookexplorer.ui.other.BookDetailScreen
import com.example.bookexplorer.ui.booklist.BookListScreen
import com.example.bookexplorer.ui.favorite.FavoritesScreen
import com.example.bookexplorer.ui.home.HomeScreen

@Composable
fun NavigationComponent(navController: NavHostController, modifier : Modifier) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") { HomeScreen(navController) }
        composable("favorites") { FavoritesScreen(navController) }
        composable(route = "booklist") { BookListScreen(navController) }
        composable("detail/{bookId}") { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId")
            BookDetailScreen(bookId = bookId, onBack = { navController.popBackStack() })
        }
    }
}