package com.sulman.hisab.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sulman.hisab.data.model.Category
import com.sulman.hisab.data.model.CategorySpend
import com.sulman.hisab.data.model.Entry
import com.sulman.hisab.data.model.EntryType
import com.sulman.hisab.data.repository.EntryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

enum class ActivityFilter { ALL, EXPENSES, INCOME }

data class HomeUiState(
    val month: LocalDate = LocalDate.now(),
    val entries: List<Entry> = emptyList(),
    val filter: ActivityFilter = ActivityFilter.ALL,
    val monthlyBudgetPaisa: Long = 7_500_000
) {
    val incomePaisa: Long
        get() = entries.filter { it.type == EntryType.INCOME }.sumOf { it.amountPaisa }

    val expensePaisa: Long
        get() = entries.filter { it.type == EntryType.EXPENSE }.sumOf { it.amountPaisa }

    val balancePaisa: Long get() = incomePaisa - expensePaisa

    val budgetLeftPaisa: Long get() = monthlyBudgetPaisa - expensePaisa

    val budgetUsedFraction: Float
        get() = if (monthlyBudgetPaisa == 0L) 0f
        else (expensePaisa.toFloat() / monthlyBudgetPaisa).coerceIn(0f, 1f)

    val topCategories: List<CategorySpend>
        get() = entries
            .filter { it.type == EntryType.EXPENSE }
            .groupBy { it.category }
            .map { (category, rows) -> CategorySpend(category, rows.sumOf { it.amountPaisa }) }
            .sortedByDescending { it.amountPaisa }
            .take(4)

    val visibleEntries: List<Entry>
        get() = when (filter) {
            ActivityFilter.ALL -> entries
            ActivityFilter.EXPENSES -> entries.filter { it.type == EntryType.EXPENSE }
            ActivityFilter.INCOME -> entries.filter { it.type == EntryType.INCOME }
        }
}

class HomeViewModel(private val repository: EntryRepository) : ViewModel() {

    private val month = LocalDate.now()
    private val filter = MutableStateFlow(ActivityFilter.ALL)

    val uiState: StateFlow<HomeUiState> =
        combine(repository.entriesForMonth(month), filter) { entries, selected ->
            HomeUiState(month = month, entries = entries, filter = selected)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState(month = month))

    init {
        viewModelScope.launch { repository.seedSampleMonthIfEmpty() }
    }

    fun setFilter(selected: ActivityFilter) {
        filter.value = selected
    }

    fun addEntry(title: String, category: Category, type: EntryType, amountRupees: Double) {
        if (title.isBlank() || amountRupees <= 0) return
        viewModelScope.launch { repository.addEntry(title, category, type, amountRupees) }
    }

    fun deleteEntry(entry: Entry) {
        viewModelScope.launch { repository.deleteEntry(entry.id) }
    }

    companion object {
        fun factory(repository: EntryRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    HomeViewModel(repository) as T
            }
    }
}
