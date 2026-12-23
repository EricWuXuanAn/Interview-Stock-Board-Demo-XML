package com.wuxuanan.interviewstockboardxml.data

import com.wuxuanan.interviewstockboardxml.ui.uiState.StockDetail
import com.wuxuanan.interviewstockboardxml.ui.uiState.StockDetailUiState
import com.wuxuanan.interviewstockboardxml.ui.uiState.StockUiState
import com.wuxuanan.interviewstockboardxml.utils.StockCache
import com.wuxuanan.interviewstockboardxml.utils.StockUtils

class StockRepository(
    private val stockApiService: StockApiService,
) {
    suspend fun getMarketStockInfo(): List<StockUiState> {
        val dailyStockData = stockApiService.fetchExchangeReportDayAll()
        val averageStockData = stockApiService.fetchExchangeReportAvgAll()

        val averageByCode = averageStockData.associateBy { it.code }

        val stockList = dailyStockData.map { daily ->
            val average = averageByCode[daily.code]
            val closingPrice = daily.closingPrice.toDoubleOrNull()
            val priceChange = daily.change.toDoubleOrNull()
            val changePercent = StockUtils.calculateChangePercent(closingPrice, priceChange)

            StockUiState(
                code = daily.code,
                name = daily.name,
                closingPrice = daily.closingPrice.toDoubleOrNull(),
                monthlyAveragePrice = average?.monthlyAveragePrice?.toDoubleOrNull(),
                priceChange = daily.change.toDoubleOrNull(),
                changePercent = changePercent,
                tradeVolume = daily.tradeVolume.toLongOrNull(),
                tradeValue = daily.tradeValue.toLongOrNull(),
                transactionCount = daily.transaction.toLongOrNull(),
                openingPrice = daily.openingPrice.toDoubleOrNull(),
                highestPrice = daily.highestPrice.toDoubleOrNull(),
                lowestPrice = daily.lowestPrice.toDoubleOrNull(),
            )
        }

        StockCache.saveMarketStocks(stockList)
        return stockList
    }

    @Suppress("SpellCheckingInspection")
    suspend fun getStockDetail(code: String): StockDetailUiState {
        val cachedStockDetail = StockCache.getStockDetail(code)
        if (cachedStockDetail != null) {
            return StockDetailUiState(stockDetail = cachedStockDetail)
        }

        val stockUiState = StockCache.getStockUiState(code)
            ?: return StockDetailUiState(
                errorMessage = "找不到市場快取資料，請先重新載入市場資料"
            )

        val cachedBwibbuData = StockCache.getBwibbuDataCacheMap()
        val bwibbuDataCacheMap = if (cachedBwibbuData != null) {
            cachedBwibbuData
        } else {
            val fetchedBwibbuData = stockApiService.fetchExchangeReportAll()
                .associateBy { it.code }
            StockCache.saveBwibbuDataCacheMap(fetchedBwibbuData)
            fetchedBwibbuData
        }

        val bwibbuData = bwibbuDataCacheMap[code]
        val stockDetail = StockDetail(
            code = stockUiState.code,
            name = bwibbuData?.name ?: stockUiState.name,
            closingPrice = stockUiState.closingPrice,
            monthlyAveragePrice = stockUiState.monthlyAveragePrice,
            priceChange = stockUiState.priceChange,
            changePercent = stockUiState.changePercent,
            tradeVolume = stockUiState.tradeVolume,
            tradeValue = stockUiState.tradeValue,
            transactionCount = stockUiState.transactionCount,
            openingPrice = stockUiState.openingPrice,
            highestPrice = stockUiState.highestPrice,
            lowestPrice = stockUiState.lowestPrice,
            dividendYield = bwibbuData?.dividendYield?.toDoubleOrNull(),
            prRatio = bwibbuData?.prRatio?.toDoubleOrNull(),
            pbRatio = bwibbuData?.pbRatio?.toDoubleOrNull(),
        )

        StockCache.saveStockDetail(code, stockDetail)

        return StockDetailUiState(
            stockDetail = stockDetail
        )
    }
}