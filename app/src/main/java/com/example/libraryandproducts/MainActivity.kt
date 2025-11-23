package com.example.libraryandproducts

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Используем this (Activity является Context)
        database = Room.databaseBuilder(this, AppDatabase::class.java, "library-database").build()

        findViewById<Button>(R.id.btnAddBook).setOnClickListener {
            val book = Book(title = "The new book", author = "Author")
            lifecycleScope.launch {
                database.bookDao().insertBook(book)
            }
        }
    }
}