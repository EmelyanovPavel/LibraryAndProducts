package com.example.libraryandproducts

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Book::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
}
val applicationContext: Context
    get() {
        return applicationContext
    }

val database = Room.databaseBuilder(
    applicationContext,
    AppDatabase::class.java,
    "library-database"
).build()