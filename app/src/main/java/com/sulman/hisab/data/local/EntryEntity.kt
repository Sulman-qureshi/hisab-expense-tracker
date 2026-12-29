package com.sulman.hisab.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.sulman.hisab.data.model.Category
import com.sulman.hisab.data.model.Entry
import com.sulman.hisab.data.model.EntryType

@Entity(tableName = "entries")
data class EntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String,
    val type: String,
    // paisa, so totals never drift on floating point
    val amountPaisa: Long,
    val createdAt: Long
) {
    fun toEntry(): Entry = Entry(
        id = id,
        title = title,
        category = Category.fromName(category),
        type = if (type == EntryType.INCOME.name) EntryType.INCOME else EntryType.EXPENSE,
        amountPaisa = amountPaisa,
        createdAt = createdAt
    )

    companion object {
        fun from(entry: Entry): EntryEntity = EntryEntity(
            id = entry.id,
            title = entry.title,
            category = entry.category.name,
            type = entry.type.name,
            amountPaisa = entry.amountPaisa,
            createdAt = entry.createdAt
        )
    }
}
