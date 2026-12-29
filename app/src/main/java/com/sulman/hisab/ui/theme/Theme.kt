package com.sulman.hisab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val HisabColors = lightColorScheme(
    primary = DeepGreen,
    onPrimary = OnDeepGreen,
    secondary = LimeOlive,
    onSecondary = CardWhite,
    tertiary = Mustard,
    background = ScreenMint,
    onBackground = Ink,
    surface = CardWhite,
    onSurface = Ink,
    surfaceVariant = MintSoft,
    onSurfaceVariant = MutedInk,
    outline = MintLine,
    error = Brick
)

private val HisabTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 27.sp,
        lineHeight = 32.sp
    ),
    titleMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 15.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 11.sp, letterSpacing = 0.8.sp)
)

@Composable
fun HisabTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = HisabColors, typography = HisabTypography, content = content)
}
