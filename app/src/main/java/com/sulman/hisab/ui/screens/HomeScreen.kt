package com.sulman.hisab.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sulman.hisab.ui.ActivityFilter
import com.sulman.hisab.ui.HomeViewModel
import com.sulman.hisab.ui.components.BalanceCard
import com.sulman.hisab.ui.components.BudgetCard
import com.sulman.hisab.ui.components.CategoryBreakdownCard
import com.sulman.hisab.ui.components.EntryRow
import com.sulman.hisab.ui.theme.CardWhite
import com.sulman.hisab.ui.theme.DeepGreen
import com.sulman.hisab.ui.theme.Ink
import com.sulman.hisab.ui.theme.LimeOlive
import com.sulman.hisab.ui.theme.MintLine
import com.sulman.hisab.ui.theme.MutedInk
import com.sulman.hisab.ui.theme.OnDeepGreen
import com.sulman.hisab.ui.theme.Sage
import com.sulman.hisab.ui.theme.ScreenMint
import com.sulman.hisab.ui.theme.Sun
import com.sulman.hisab.ui.theme.SunSoft
import java.time.format.DateTimeFormatter
import java.util.Locale

private val monthFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH)

@Composable
fun HomeScreen(viewModel: HomeViewModel) {
    val state by viewModel.uiState.collectAsState()
    var showAddSheet by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var snackbarMessage by remember { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            snackbarMessage = null
        }
    }

    Scaffold(
        containerColor = ScreenMint,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddSheet = true },
                containerColor = Sun,
                contentColor = DeepGreen,
                shape = RoundedCornerShape(999.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = null)
                Spacer(Modifier.size(6.dp))
                Text("Add entry", fontWeight = FontWeight.Bold)
            }
        },
        bottomBar = {
            NavigationBar(containerColor = CardWhite, tonalElevation = 0.dp) {
                val tabs = listOf(
                    Triple(Icons.Filled.Home, "Home", 0),
                    Triple(Icons.Filled.List, "Activity", 1),
                    Triple(Icons.Filled.BarChart, "Budget", 2),
                    Triple(Icons.Filled.Settings, "Settings", 3)
                )
                tabs.forEach { (icon, label, index) ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontWeight = FontWeight.SemiBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DeepGreen,
                            selectedTextColor = DeepGreen,
                            indicatorColor = Sage,
                            unselectedIconColor = MutedInk,
                            unselectedTextColor = MutedInk
                        )
                    )
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(start = 22.dp, end = 22.dp, top = 16.dp, bottom = 96.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column {
                        Text(
                            state.month.format(monthFormatter).uppercase(),
                            color = MutedInk,
                            style = MaterialTheme.typography.labelSmall
                        )
                        Text(
                            "Assalam-o-Alaikum",
                            fontFamily = FontFamily.Serif,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(SunSoft)
                            .border(1.dp, MintLine, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "S",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF8A6410)
                        )
                    }
                }
                Spacer(Modifier.height(18.dp))
                BalanceCard(state)
                Spacer(Modifier.height(16.dp))
                BudgetCard(state)
                Spacer(Modifier.height(16.dp))
                CategoryBreakdownCard(state.topCategories)
                Spacer(Modifier.height(22.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text("Recent activity", style = MaterialTheme.typography.titleMedium)
                    Text("See all", color = LimeOlive, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterTab("All", state.filter == ActivityFilter.ALL) {
                        viewModel.setFilter(ActivityFilter.ALL)
                    }
                    FilterTab("Expenses", state.filter == ActivityFilter.EXPENSES) {
                        viewModel.setFilter(ActivityFilter.EXPENSES)
                    }
                    FilterTab("Income", state.filter == ActivityFilter.INCOME) {
                        viewModel.setFilter(ActivityFilter.INCOME)
                    }
                }
                Spacer(Modifier.height(6.dp))
            }

            if (state.visibleEntries.isEmpty()) {
                item {
                    Text(
                        "Nothing here yet for this month.",
                        color = MutedInk,
                        fontSize = 13.5.sp,
                        modifier = Modifier.padding(vertical = 26.dp)
                    )
                }
            } else {
                items(state.visibleEntries, key = { it.id }) { entry ->
                    EntryRow(entry)
                    HorizontalDivider(color = Color(0xFFE1EFE4))
                }
            }
        }
    }

    if (showAddSheet) {
        AddEntrySheet(
            onDismiss = { showAddSheet = false },
            onSave = { title, category, type, amount ->
                viewModel.addEntry(title, category, type, amount)
                showAddSheet = false
                snackbarMessage = if (type.name == "INCOME") {
                    "Income added to this month"
                } else {
                    "Expense added to this month"
                }
            }
        )
    }
}

@Composable
private fun FilterTab(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, fontWeight = FontWeight.SemiBold) },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = CardWhite,
            labelColor = MutedInk,
            selectedContainerColor = DeepGreen,
            selectedLabelColor = OnDeepGreen
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = MintLine,
            selectedBorderColor = DeepGreen
        )
    )
}
