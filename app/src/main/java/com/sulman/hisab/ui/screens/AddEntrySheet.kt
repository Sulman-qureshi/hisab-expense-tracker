package com.sulman.hisab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sulman.hisab.data.model.Category
import com.sulman.hisab.data.model.EntryType
import com.sulman.hisab.ui.theme.Brick
import com.sulman.hisab.ui.theme.CardWhite
import com.sulman.hisab.ui.theme.DeepGreen
import com.sulman.hisab.ui.theme.Ink
import com.sulman.hisab.ui.theme.MintLine
import com.sulman.hisab.ui.theme.MutedInk
import com.sulman.hisab.ui.theme.OnDeepGreen
import com.sulman.hisab.ui.theme.Sage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEntrySheet(
    onDismiss: () -> Unit,
    onSave: (title: String, category: Category, type: EntryType, amountRupees: Double) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var type by remember { mutableStateOf(EntryType.EXPENSE) }
    var title by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(Category.GROCERIES) }
    var showErrors by remember { mutableStateOf(false) }

    val amount = amountText.toDoubleOrNull()
    val titleValid = title.isNotBlank()
    val amountValid = amount != null && amount > 0

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = CardWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 30.dp)
        ) {
            Text(
                "Add entry",
                fontFamily = FontFamily.Serif,
                fontSize = 21.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(16.dp))

            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = type == EntryType.EXPENSE,
                    onClick = {
                        type = EntryType.EXPENSE
                        category = Category.GROCERIES
                    },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                ) { Text("Expense", fontWeight = FontWeight.Bold) }
                SegmentedButton(
                    selected = type == EntryType.INCOME,
                    onClick = {
                        type = EntryType.INCOME
                        category = Category.SALARY
                    },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                ) { Text("Income", fontWeight = FontWeight.Bold) }
            }
            Spacer(Modifier.height(16.dp))

            FieldLabel("Title")
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("e.g. Groceries at Imtiaz", color = MutedInk) },
                singleLine = true,
                isError = showErrors && !titleValid,
                supportingText = {
                    if (showErrors && !titleValid) Text("Give the entry a short title.")
                },
                colors = fieldColors(),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            FieldLabel("Amount (Rs)")
            OutlinedTextField(
                value = amountText,
                onValueChange = { input -> amountText = input.filter { it.isDigit() || it == '.' } },
                placeholder = { Text("e.g. 4500", color = MutedInk) },
                singleLine = true,
                isError = showErrors && !amountValid,
                supportingText = {
                    if (showErrors && !amountValid) Text("Enter an amount above zero.")
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                colors = fieldColors(),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            FieldLabel("Category")
            // Chips wrap better than a dropdown for this many options.
            CategoryChips(
                categories = Category.forType(type),
                selected = category,
                onSelect = { category = it }
            )
            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    if (titleValid && amountValid) {
                        onSave(title.trim(), category, type, amount ?: 0.0)
                    } else {
                        showErrors = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = DeepGreen, contentColor = OnDeepGreen),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text(
                    if (type == EntryType.INCOME) "Save income" else "Save expense",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            TextButton(onClick = onDismiss, modifier = Modifier.fillMaxWidth()) {
                Text("Cancel", color = MutedInk, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun FieldLabel(text: String) {
    Text(
        text.uppercase(),
        color = MutedInk,
        style = MaterialTheme.typography.labelSmall,
        modifier = Modifier.padding(bottom = 7.dp)
    )
}

@Composable
private fun CategoryChips(
    categories: List<Category>,
    selected: Category,
    onSelect: (Category) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        categories.chunked(3).forEach { rowCategories ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowCategories.forEach { item ->
                    FilterChip(
                        selected = item == selected,
                        onClick = { onSelect(item) },
                        label = { Text(item.label, fontWeight = FontWeight.SemiBold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Sage,
                            selectedLabelColor = Ink
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = item == selected,
                            borderColor = MintLine,
                            selectedBorderColor = DeepGreen
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = DeepGreen,
    unfocusedBorderColor = MintLine,
    errorBorderColor = Brick,
    focusedContainerColor = CardWhite,
    unfocusedContainerColor = CardWhite
)
