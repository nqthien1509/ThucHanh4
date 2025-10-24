package com.example.thuchanh4_baitap1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thuchanh4_baitap1.viewmodel.LibraryViewModel

@Composable
fun StudentListScreen(viewModel: LibraryViewModel) {
    val students = viewModel.students
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Danh sách sinh viên:", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(students.size) { index ->
                val student = students[index]
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("Tên: ${student.name}")
                    Text("Sách đã mượn: ${student.borrowedBooks.joinToString { it.title }}")
                }
            }
        }
    }
}