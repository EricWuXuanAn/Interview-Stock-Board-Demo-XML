package com.wuxuanan.interviewstockboardxml.ui.uiState

data class StockDetailUiState(
    val isLoading: Boolean = false,
    val stockDetail: StockDetail? = null,
    val errorMessage: String? = null
)

data class StockDetail(
    val code: String = "",
    val name: String = "",
    val closingPrice: Double? = null,
    val monthlyAveragePrice: Double? = null,
    val priceChange: Double? = null,
    val changePercent: Double? = null,
    val tradeVolume: Long? = null,
    val tradeValue: Long? = null,
    val transactionCount: Long? = null,
    val openingPrice: Double? = null,
    val highestPrice: Double? = null,
    val lowestPrice: Double? = null,
    val dividendYield: Double? = null,
    val prRatio: Double? = null,
    val pbRatio: Double? = null,
)
