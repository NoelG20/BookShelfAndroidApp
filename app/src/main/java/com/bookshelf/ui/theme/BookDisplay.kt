package com.bookshelf.ui.theme


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.bookshelf.data.Book
import com.bookshelf.R



@Composable
fun BookDisplay(book: Book, actions: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = book.title, style = MaterialTheme.typography.titleSmall)
                Text(text = book.author, style = MaterialTheme.typography.bodyMedium)
              //  Text(text = book.coverUrl ?: "NO COVER URL") just to test cover loading or not
            }


            AsyncImage(
                model = book.coverUrl,
                contentDescription = book.title,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.ic_book_placeholder), //fixed my drawables to add
                error = painterResource(R.drawable.ic_broken_image),
                modifier = Modifier.size(width = 70.dp, height = 105.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))

            actions()
        }
    }
}