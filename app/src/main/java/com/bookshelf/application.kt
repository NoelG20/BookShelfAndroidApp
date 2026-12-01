package com.bookshelf

import android.app.Application
import com.bookshelf.data.BookDatabase
import com.bookshelf.data.BookRepository
import com.bookshelf.data.BookRepositoryImpl
import com.bookshelf.data.NetworkClient

class BookShelfApplication : Application() {
    val bookRepository: BookRepository by lazy {
        val dao = BookDatabase.getDatabase(this).bookDao()
        BookRepositoryImpl(NetworkClient.apiService, dao)
    }
}