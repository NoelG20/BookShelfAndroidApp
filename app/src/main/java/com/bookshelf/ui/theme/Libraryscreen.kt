package com.bookshelf.ui.theme


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LibraryScreen() {
    val viewModel: LibraryViewModel = viewModel(factory = LibraryViewModel.Factory)
    val books by viewModel.books.collectAsStateWithLifecycle()

    if (books.isEmpty()) {
        Text(
            text = "No saved books. Search for a book and add it here.",
            modifier = Modifier.padding(20.dp)
        )
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {



            items(items = books, key = { book -> book.id }) { book ->
                BookDisplay(book = book) {
                    // read status: switch on = Completed, off = Reading (Switch is from M4)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Switch(
                            checked = book.isCompleted,
                            onCheckedChange = { viewModel.toggleCompleted(book) }
                        )
                        if (book.isCompleted) {
                            Text("Completed", style = MaterialTheme.typography.labelSmall)
                        } else {
                            Text("Reading", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    IconButton(onClick = { viewModel.deleteBook(book) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Remove from library")
                    }
                }
            }
        }
    }
}