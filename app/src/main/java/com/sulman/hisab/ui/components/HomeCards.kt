package com.sulman.hisab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sulman.hisab.data.model.CategorySpend
import com.sulman.hisab.ui.HomeUiState
import com.sulman.hisab.ui.theme.BalanceMuted
import com.sulman.hisab.ui.theme.Brick
import com.sulman.hisab.ui.theme.CardWhite
import com.sulman.hisab.ui.theme.DeepGreen
import com.sulman.hisab.ui.theme.MintLine
import com.sulman.hisab.ui.theme.MintSoft
import com.sulman.hisab.ui.theme.Mustard
import com.sulman.hisab.ui.theme.MutedInk
import com.sulman.hisab.ui.theme.OnDeepGreen
import com.sulman.hisab.ui.theme.categoryColor
import com.sulman.hisab.util.formatRupees
import com.sulman.hisab.util.formatRupeesPlain
import kotlin.math.roundToInt

@Composable
fun BalanceCard(state: HomeUiState, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(DeepGreen)
            .padding(22.dp)
    ) {
        Text(
            text = "TOTAL BALANCE",
            color = BalanceMuted,
            style = MaterialTheme.typography.labelSmall
        )
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(text = "Rs ", color = BalanceMuted, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Text(
                text = formatRupeesPlain(state.balancePaisa),
                color = OnDeepGreen,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = if (state.balancePaisa >= 0) {
                "Left from this month's income after all spending so far."
            } else {
                "Spending has passed this month's income."
            },
            color = BalanceMuted,
            fontSize = 12.5.sp
        )
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IncomeExpenseBox(
                label = "Income",
                amountPaisa = state.incomePaisa,
                dotColor = Color(0xFF9CCB4F),
                modifier = Modifier.weight(1f)
            )
            IncomeExpenseBox(
                label = "Expenses",
                amountPaisa = state.expensePaisa,
                dotColor = Color(0xFFF2C94C),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun IncomeExpenseBox(label: String, amountPaisa: Long, dotColor: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0x1AFFFFFF))
            .border(1.dp, Color(0x29FFFFFF), RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(7.dp).clip(CircleShape).background(dotColor))
            Spacer(Modifier.width(6.dp))
            Text(label.uppercase(), color = BalanceMuted, style = MaterialTheme.typography.labelSmall)
        }
        Spacer(Modifier.height(4.dp))
        Text(formatRupees(amountPaisa), color = OnDeepGreen, fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun BudgetCard(state: HomeUiState, modifier: Modifier = Modifier) {
    val percentUsed = (state.budgetUsedFraction * 100).roundToInt()
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(CardWhite)
            .border(1.dp, MintLine, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Monthly budget", style = MaterialTheme.typography.titleMedium)
            Text("$percentUsed% used", color = MutedInk, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Spent ${formatRupees(state.expensePaisa)}", color = MutedInk, fontSize = 13.sp)
            Text("Limit ${formatRupees(state.monthlyBudgetPaisa)}", color = MutedInk, fontSize = 13.sp)
        }
        Spacer(Modifier.height(9.dp))
        LinearProgressIndicator(
            progress = { state.budgetUsedFraction },
            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(999.dp)),
            color = if (percentUsed >= 90) Brick else Mustard,
            trackColor = MintSoft
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = if (state.budgetLeftPaisa >= 0) {
                "${formatRupees(state.budgetLeftPaisa)} still available for the rest of the month."
            } else {
                "${formatRupees(-state.budgetLeftPaisa)} over the monthly limit."
            },
            color = MutedInk,
            fontSize = 12.5.sp
        )
    }
}

@Composable
fun CategoryBreakdownCard(categories: List<CategorySpend>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(CardWhite)
            .border(1.dp, MintLine, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Text("Where it went", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))
        if (categories.isEmpty()) {
            Text("No expenses recorded yet this month.", color = MutedInk, fontSize = 13.sp)
        } else {
            val topAmount = categories.first().amountPaisa.coerceAtLeast(1)
            categories.forEach { spend ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(Modifier.width(96.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(7.dp).clip(CircleShape)
                                .background(categoryColor(spend.category))
                        )
                        Spacer(Modifier.width(7.dp))
                        Text(spend.category.label, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                    LinearProgressIndicator(
                        progress = { spend.amountPaisa.toFloat() / topAmount },
                        modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(999.dp)),
                        color = categoryColor(spend.category),
                        trackColor = MintSoft
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        formatRupees(spend.amountPaisa),
                        color = MutedInk,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
