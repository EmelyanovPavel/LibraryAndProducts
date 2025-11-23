package com.example.libraryandproducts

// Категория товаров (ленивая загрузка данных)
class ProductCategory(name: String) {
    val products: List<String> by lazy {
        println("UpLoading data: $name")
        // Имитация загрузки из сети/БД
        listOf(
            "$name — The first product",
            "$name — The second product",
            "$name — The third product"
        )
    }
}

// Менеджер склада (делегирует загрузку категорий)
class WarehouseManager {
    private val categories = mutableMapOf<String, ProductCategory>()

    // Делегированное свойство: создаёт категорию при первом обращении
    fun getCategory(name: String): ProductCategory {
        return categories.getOrPut(name) { ProductCategory(name) }
    }
}

fun main() {
    val warehouse = WarehouseManager()

    // Данные загружаются только при первом обращении
    println(warehouse.getCategory("Fruits").products)
    println(warehouse.getCategory("Vegetables").products)
    println(warehouse.getCategory("Drinks").products)

    // Повторное обращение — данные уже загружены
    println(warehouse.getCategory("Fruits").products)
}