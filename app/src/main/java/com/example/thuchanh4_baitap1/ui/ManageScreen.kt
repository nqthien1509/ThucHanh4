package com.example.thuchanh4_baitap1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thuchanh4_baitap1.viewmodel.LibraryViewModel

@Composable
fun ManageScreen(viewModel: LibraryViewModel) {
    val students = viewModel.students
    val books = viewModel.books
    var selectedStudent by remember { mutableStateOf(students.firstOrNull()) }
    val selectedBooks = remember { mutableStateListOf<Int>() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Chọn sinh viên:")
        DropdownMenuBox(
            items = students.map { it.name },
            selectedItem = selectedStudent?.name ?: "",
            onItemSelected = { name -> selectedStudent = students.find { it.name == name } }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Chọn sách để mượn:")
        LazyColumn {
            items(books.size) { index ->
                val book = books[index]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                        .toggleable(
                            value = selectedBooks.contains(book.id),
                            onValueChange = {
                                if (selectedBooks.contains(book.id)) {
                                    selectedBooks.remove(book.id)
                                } else {
                                    selectedBooks.add(book.id)
                                }
                            }
                        )
                ) {
                    Checkbox(
                        checked = selectedBooks.contains(book.id),
                        onCheckedChange = null
                    )
                    Text(book.title, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            selectedStudent?.let { student ->
                viewModel.borrowBooks(student.id, selectedBooks.toList())
                selectedBooks.clear()
            }
        }) {
            Text("Thêm")
        }
    }
}