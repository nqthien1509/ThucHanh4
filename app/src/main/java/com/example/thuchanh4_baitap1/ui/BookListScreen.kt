package com.example.thuchanh4_baitap1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thuchanh4_baitap1.viewmodel.LibraryViewModel

@Composable
fun BookListScreen(viewModel: LibraryViewModel) {
    val books = viewModel.books
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Danh sách sách:", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(books.size) { index ->
                Text(books[index].title, modifier = Modifier.padding(8.dp))
            }
        }
    }
}