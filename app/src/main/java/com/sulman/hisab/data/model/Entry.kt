package com.sulman.hisab.data.model

enum class EntryType { EXPENSE, INCOME }

enum class Category(val label: String) {
    HOUSING("Housing"),
    GROCERIES("Groceries"),
    BILLS("Bills"),
    TRANSPORT("Transport"),
    DINING("Dining"),
    HEALTH("Health"),
    SALARY("Salary"),
    FREELANCE("Freelance"),
    OTHER("Other");

    companion object {
        fun forType(type: EntryType): List<Category> = when (type) {
            EntryType.EXPENSE -> listOf(HOUSING, GROCERIES, BILLS, TRANSPORT, DINING, HEALTH, OTHER)
            EntryType.INCOME -> listOf(SALARY, FREELANCE, OTHER)
        }

        fun fromName(name: String): Category =
            entries.firstOrNull { it.name == name } ?: OTHER
    }
}

data class Entry(
    val id: Long = 0,
    val title: String,
    val category: Category,
    val type: EntryType,
    val amountPaisa: Long,
    val createdAt: Long
) {
    val amountRupees: Double get() = amountPaisa / 100.0
}

data class CategorySpend(val category: Category, val amountPaisa: Long)
