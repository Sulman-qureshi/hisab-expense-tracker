package com.sulman.hisab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sulman.hisab.data.model.Category
import com.sulman.hisab.data.model.Entry
import com.sulman.hisab.data.model.EntryType
import com.sulman.hisab.ui.theme.Ink
import com.sulman.hisab.ui.theme.LeafGreen
import com.sulman.hisab.ui.theme.MutedInk
import com.sulman.hisab.ui.theme.categoryBackground
import com.sulman.hisab.ui.theme.categoryColor
import com.sulman.hisab.util.formatRupees
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val dayFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("d MMM", Locale.ENGLISH)

private fun iconFor(category: Category): ImageVector = when (category) {
    Category.HOUSING -> Icons.Filled.Home
    Category.GROCERIES -> Icons.Filled.ShoppingBasket
    Category.BILLS -> Icons.Filled.ReceiptLong
    Category.TRANSPORT -> Icons.Filled.DirectionsCar
    Category.DINING -> Icons.Filled.Restaurant
    Category.HEALTH -> Icons.Filled.LocalHospital
    Category.SALARY -> Icons.Filled.AccountBalanceWallet
    Category.FREELANCE -> Icons.Filled.Work
    Category.OTHER -> Icons.Filled.ReceiptLong
}

@Composable
fun EntryRow(entry: Entry, modifier: Modifier = Modifier) {
    val dateText = Instant.ofEpochMilli(entry.createdAt)
        .atZone(ZoneId.systemDefault())
        .format(dayFormatter)
    val isIncome = entry.type == EntryType.INCOME

    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 13.dp, horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(categoryBackground(entry.category)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = iconFor(entry.category),
                contentDescription = null,
                tint = categoryColor(entry.category),
                modifier = Modifier.size(21.dp)
            )
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(
                entry.title,
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text("${entry.category.label} · $dateText", color = MutedInk, fontSize = 12.5.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = (if (isIncome) "+ " else "− ") + formatRupees(entry.amountPaisa),
                color = if (isIncome) LeafGreen else Ink,
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (isIncome) "Received" else "Paid",
                color = MutedInk,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
