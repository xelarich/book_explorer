package com.example.bookexplorer.ui.booklist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel


@Composable
fun BookListScreen(
    navController: NavController,
    viewModel: BookListViewModel = koinViewModel()
) {
    val uiState = viewModel.uiState.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.handleIntent(BookListIntent.Refresh)
    }

    when (val state = uiState.value) {
        is BookListUiState.Loading -> {
            Text("Loading...")
        }
        is BookListUiState.Error -> {
            Text("Error: ${state.message}")
        }
        is BookListUiState.Success -> {
            PullToRefreshBox(
                onRefresh = { viewModel.handleIntent(BookListIntent.Refresh) },
                isRefreshing = false,
                modifier = Modifier.padding(8.dp)
            ) {
                LazyColumn {
                    items(state.books.size) { index ->
                        val book = state.books[index]
                        BookItem(
                            title = book.title,
                            author = book.author,
                            onClick = {
                                navController.navigate("detail/${book.id}")
                            })
                    }
                }
            }
        }
        else -> Text("Error: Unknown state")
    }
}

@Composable
fun BookItem( title: String, author: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .clickable { onClick }
            .padding(8.dp)
    ) {
        AsyncImage(
            model = "https://covers.openlibrary.org/b/id/10523358-M.jpg",
            contentDescription = null,
            modifier = Modifier
                .size(64.dp)

        )
        Column {
            Text("Title: $title")
            Text("Author: $author")
        }
    }
}