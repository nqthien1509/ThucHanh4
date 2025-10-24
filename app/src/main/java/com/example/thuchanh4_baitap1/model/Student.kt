package com.example.thuchanh4_baitap1.model

data class Student(val id: Int, val name: String, val borrowedBooks: MutableList<Book> = mutableListOf())
