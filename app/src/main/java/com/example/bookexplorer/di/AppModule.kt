package com.example.bookexplorer.di

import com.example.bookexplorer.data.repository.BookListRepositoryImpl
import com.example.bookexplorer.data.repository.FavoriteRepositoryImpl
import com.example.bookexplorer.domain.repository.BookListRepository
import com.example.bookexplorer.domain.repository.FavoriteRepository
import com.example.bookexplorer.ui.booklist.BookListViewModel
import com.example.bookexplorer.ui.favorite.FavoriteViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::BookListRepositoryImpl){bind<BookListRepository>()}
    singleOf(::FavoriteRepositoryImpl){bind<FavoriteRepository>()}
}

val viewModelModule = module {
    viewModelOf(::BookListViewModel)
    viewModelOf(::FavoriteViewModel)
}