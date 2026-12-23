package com.wuxuanan.interviewstockboardxml.utils

import kotlin.math.round

object StockUtils {
    fun calculateChangePercent(closingPrice: Double?, priceChange: Double?): Double {
        val changePercent = if (closingPrice != null && priceChange != null) {
            val previousPrice = closingPrice - priceChange

            if (previousPrice > 0) {
                priceChange / previousPrice * 100
            } else {
                null
            }
        } else {
            null
        }
        return changePercent ?: 0.0
    }

    fun formatPrice(value: Double?): String {
        if (value == null || !value.isFinite() || kotlin.math.abs(value) >= Long.MAX_VALUE / 100.0) {
            return "—"
        }
        val cents = round(value * 100).toLong()
        val sign = if (cents < 0) "-" else ""
        val absoluteCents = kotlin.math.abs(cents)
        return "$sign${formatInteger(absoluteCents / 100)}.${
            (absoluteCents % 100).toString().padStart(2, '0')
        }"
    }

    fun formatInteger(value: Long): String {
        val text = value.toString()
        val sign = if (text.startsWith("-")) "-" else ""
        return sign + text.removePrefix("-").reversed().chunked(3).joinToString(",").reversed()
    }

    fun formatSignedPrice(value: Double): String {
        val formatted = formatPrice(value)
        return if (value > 0 && formatted != "—") "+$formatted" else formatted
    }
}
