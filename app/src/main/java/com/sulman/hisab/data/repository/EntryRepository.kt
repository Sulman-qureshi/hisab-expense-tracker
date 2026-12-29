package com.sulman.hisab.data.repository

import com.sulman.hisab.data.local.EntryDao
import com.sulman.hisab.data.local.EntryEntity
import com.sulman.hisab.data.model.Category
import com.sulman.hisab.data.model.Entry
import com.sulman.hisab.data.model.EntryType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.ZoneId

class EntryRepository(private val dao: EntryDao) {

    fun entriesForMonth(month: LocalDate): Flow<List<Entry>> {
        val zone = ZoneId.systemDefault()
        val start = month.withDayOfMonth(1).atStartOfDay(zone).toInstant().toEpochMilli()
        val end = month.withDayOfMonth(1).plusMonths(1)
            .atStartOfDay(zone).toInstant().toEpochMilli()
        return dao.entriesBetween(start, end).map { rows -> rows.map { it.toEntry() } }
    }

    suspend fun addEntry(
        title: String,
        category: Category,
        type: EntryType,
        amountRupees: Double
    ) {
        dao.insert(
            EntryEntity(
                title = title.trim(),
                category = category.name,
                type = type.name,
                amountPaisa = Math.round(amountRupees * 100),
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun deleteEntry(id: Long) = dao.deleteById(id)

    // First launch only, so the home screen is not empty while trying the app out.
    // TODO: drop this once onboarding asks for the opening balance instead.
    suspend fun seedSampleMonthIfEmpty() {
        if (dao.count() > 0) return
        val now = LocalDate.now()
        fun at(day: Int): Long =
            now.withDayOfMonth(day.coerceAtMost(now.lengthOfMonth()))
                .atTime(12, 0)
                .atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli()

        val sample = listOf(
            Entry(title = "Monthly salary", category = Category.SALARY, type = EntryType.INCOME, amountPaisa = 14_500_000, createdAt = at(1)),
            Entry(title = "House rent", category = Category.HOUSING, type = EntryType.EXPENSE, amountPaisa = 2_500_000, createdAt = at(5)),
            Entry(title = "Freelance payment", category = Category.FREELANCE, type = EntryType.INCOME, amountPaisa = 1_850_000, createdAt = at(12)),
            Entry(title = "Mobile recharge", category = Category.BILLS, type = EntryType.EXPENSE, amountPaisa = 120_000, createdAt = at(15)),
            Entry(title = "Groceries — Imtiaz", category = Category.GROCERIES, type = EntryType.EXPENSE, amountPaisa = 1_248_000, createdAt = at(18)),
            Entry(title = "Electricity bill", category = Category.BILLS, type = EntryType.EXPENSE, amountPaisa = 894_000, createdAt = at(20)),
            Entry(title = "Chai and dinner", category = Category.DINING, type = EntryType.EXPENSE, amountPaisa = 215_000, createdAt = at(24)),
            Entry(title = "Fuel — PSO pump", category = Category.TRANSPORT, type = EntryType.EXPENSE, amountPaisa = 650_000, createdAt = at(26)),
            Entry(title = "Pharmacy — Green Cross", category = Category.HEALTH, type = EntryType.EXPENSE, amountPaisa = 342_000, createdAt = at(28))
        )
        sample.forEach { dao.insert(EntryEntity.from(it)) }
    }
}
