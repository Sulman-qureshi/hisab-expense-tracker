package com.sulman.hisab.util

import java.text.NumberFormat
import java.util.Locale

private val pakistanLocale: Locale = Locale.Builder().setLanguage("en").setRegion("PK").build()

fun formatRupees(amountPaisa: Long): String {
    val rupees = amountPaisa / 100
    val formatted = NumberFormat.getIntegerInstance(pakistanLocale).format(kotlin.math.abs(rupees))
    return if (rupees < 0) "-Rs $formatted" else "Rs $formatted"
}

fun formatRupeesPlain(amountPaisa: Long): String =
    NumberFormat.getIntegerInstance(pakistanLocale).format(amountPaisa / 100)
