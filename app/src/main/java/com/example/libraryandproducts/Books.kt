package com.example.libraryandproducts

// Интерфейс для операций с книгами
interface BookOperations {
    fun addBook(title: String, author: String)
    fun rentBook(title: String): Boolean
}

// Делегируемый класс — реализует логику работы с книгами
class LibraryManager : BookOperations {
    private val books = mutableListOf<String>()

    override fun addBook(title: String, author: String) {
        books.add("$title by $author")
        println("The book has been added: $title by $author")
    }

    override fun rentBook(title: String): Boolean {
        val book = books.find { it.startsWith(title) }
        if (book != null) {
            books.remove(book)
            println("The book has been issued: $book")
            return true
        }
        println("The book was not found: $title")
        return false
    }
}

// Класс читателя (использует делегирование)
class Reader(private val library: BookOperations) {
    fun borrowBook(title: String) {
        library.rentBook(title)
    }
}

// Класс администратора (использует делегирование)
class Admin(private val library: BookOperations) {
    fun addNewBook(title: String, author: String) {
        library.addBook(title, author)
    }
}

fun main() {
    val libraryManager = LibraryManager()
    val reader = Reader(libraryManager)
    val admin = Admin(libraryManager)

    admin.addNewBook("Puss in boots", "Sharl Pero")
    reader.borrowBook("Puss in boots")
    reader.borrowBook("War and Peace") // не найдена
}