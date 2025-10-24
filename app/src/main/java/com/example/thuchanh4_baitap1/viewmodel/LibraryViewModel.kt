package com.example.thuchanh4_baitap1.viewmodel

import androidx.lifecycle.ViewModel
import com.example.thuchanh4_baitap1.model.Book
import com.example.thuchanh4_baitap1.model.Student

class LibraryViewModel : ViewModel() {
    var books = mutableListOf(
        Book(1, "Sách 01"),
        Book(2, "Sách 02"),
        Book(3, "Sách 03")
    )
    var students = mutableListOf(
        Student(1, "Nguyen Van A"),
        Student(2, "Nguyen Thi B"),
        Student(3, "Nguyen Van C")
    )

    fun borrowBooks(studentId: Int, bookIds: List<Int>) {
        val student = students.find { it.id == studentId }
        val borrowed = books.filter { bookIds.contains(it.id) }
        student?.borrowedBooks?.addAll(borrowed)
    }
}