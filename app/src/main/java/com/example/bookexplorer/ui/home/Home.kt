package com.example.bookexplorer.ui.home

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.bookexplorer.ui.booklist.BookListScreen

@Composable
fun HomeScreen(navController: NavController) {
    BookListScreen(navController)
}