package com.sulman.hisab.ui.theme

import androidx.compose.ui.graphics.Color
import com.sulman.hisab.data.model.Category

val ScreenMint = Color(0xFFF0F7F1)
val CardWhite = Color(0xFFFFFFFF)
val MintSoft = Color(0xFFDDEEE1)
val MintLine = Color(0xFFCFE3D4)
val DeepGreen = Color(0xFF12422C)
val LeafGreen = Color(0xFF2F7A4D)
val Sage = Color(0xFFDFF0E2)
val LimeOlive = Color(0xFF5F8F24)
val LimeSoft = Color(0xFFEAF2D8)
val Mustard = Color(0xFFDFA32A)
val Sun = Color(0xFFF2C94C)
val SunSoft = Color(0xFFFCF0C9)
val Brick = Color(0xFFB44A2E)
val Ink = Color(0xFF17251D)
val MutedInk = Color(0xFF5C6F62)
val OnDeepGreen = Color(0xFFF4FBF5)
val BalanceMuted = Color(0xFFBFE3CB)

fun categoryColor(category: Category): Color = when (category) {
    Category.HOUSING -> LeafGreen
    Category.GROCERIES -> LimeOlive
    Category.BILLS -> Color(0xFFA66E12)
    Category.TRANSPORT -> Color(0xFF52796A)
    Category.DINING -> Color(0xFFB45A2E)
    Category.HEALTH -> Color(0xFF2E8B6E)
    Category.SALARY -> DeepGreen
    Category.FREELANCE -> Color(0xFF8A6410)
    Category.OTHER -> MutedInk
}

fun categoryBackground(category: Category): Color = when (category) {
    Category.HOUSING, Category.SALARY -> Sage
    Category.GROCERIES -> LimeSoft
    Category.DINING -> Color(0xFFF7E6D8)
    Category.BILLS, Category.FREELANCE -> SunSoft
    Category.TRANSPORT -> Color(0xFFE0EDE6)
    Category.HEALTH -> Color(0xFFDCF2E9)
    Category.OTHER -> Color(0xFFE7EFE9)
}
