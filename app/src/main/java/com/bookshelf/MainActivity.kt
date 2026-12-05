package com.bookshelf


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bookshelf.ui.theme.BookShelfAndroidAppTheme
import com.bookshelf.ui.theme.NoelsReadingRoom

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookShelfAndroidAppTheme() {
                NoelsReadingRoom()
            }
        }
    }
}
