package com.example.bookexplorer.ui.booklist

sealed class BookListIntent {
    object Refresh : BookListIntent()
    data class Search(val query: String) : BookListIntent()
}