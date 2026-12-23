@file:Suppress("SpellCheckingInspection")

package com.wuxuanan.interviewstockboardxml.utils

import com.wuxuanan.interviewstockboardxml.dataClasses.BwibbuData
import com.wuxuanan.interviewstockboardxml.ui.uiState.StockDetail
import com.wuxuanan.interviewstockboardxml.ui.uiState.StockUiState

object StockCache {

    private var stockUiStateCacheMap: Map<String, StockUiState> = emptyMap()
    private var bwibbuDataCacheMap: Map<String, BwibbuData>? = null
    private val stockDetailCacheMap = mutableMapOf<String, StockDetail>()

    fun saveMarketStocks(stocks: List<StockUiState>) {
        stockUiStateCacheMap = stocks.associateBy { it.code }
        bwibbuDataCacheMap = null
        stockDetailCacheMap.clear()
    }

    fun getStockUiState(code: String): StockUiState? {
        return stockUiStateCacheMap[code]
    }

    fun getBwibbuDataCacheMap(): Map<String, BwibbuData>? {
        return bwibbuDataCacheMap
    }

    fun saveBwibbuDataCacheMap(map: Map<String, BwibbuData>) {
        bwibbuDataCacheMap = map
    }

    fun getStockDetail(code: String): StockDetail? {
        return stockDetailCacheMap[code]
    }

    fun saveStockDetail(code: String, stockDetail: StockDetail) {
        stockDetailCacheMap[code] = stockDetail
    }
}
