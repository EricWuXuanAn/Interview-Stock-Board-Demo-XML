package com.wuxuanan.interviewstockboardxml.ui.uiState

data class MarketUiState(
    // 是否正在載入資料
    val isLoading: Boolean = false,
    // 市場頁顯示的股票清單
    val stockList: List<StockUiState> = emptyList(),
    // 載入失敗時顯示的錯誤訊息
    val errorMessage: String? = null,
    // 排序選項彈窗是否顯示
    val isSortSheetVisible: Boolean = false,
    // 目前選擇的排序欄位
    val sortBy: MarketSortOption = MarketSortOption.STOCK_CODE,
    // 是否由大到小排序
    val isDescending: Boolean = false,
)

data class StockUiState(
    // 股票代碼，對應 Code
    val code: String = "",
    // 股票名稱，對應 Name
    val name: String = "",
    // 收盤價，對應 ClosingPrice
    val closingPrice: Double? = null,
    // 月平均價，對應 MonthlyAveragePrice
    val monthlyAveragePrice: Double? = null,
    // 漲跌價差，對應 Change
    val priceChange: Double? = null,
    // 漲跌幅百分比，需由收盤價與漲跌價差計算
    val changePercent: Double? = null,
    // 成交股數，對應 TradeVolume
    val tradeVolume: Long? = null,
    // 成交金額，對應 TradeValue
    val tradeValue: Long? = null,
    // 成交筆數，對應 Transaction
    val transactionCount: Long? = null,
    // 開盤價，對應 OpeningPrice
    val openingPrice: Double? = null,
    // 最高價，對應 HighestPrice
    val highestPrice: Double? = null,
    // 最低價，對應 LowestPrice
    val lowestPrice: Double? = null,
)

// 市場頁提供的排序欄位
enum class MarketSortOption {
    // 股票代碼
    STOCK_CODE,
    // 收盤價
    CLOSING_PRICE,
    // 月平均價
    MONTHLY_AVERAGE_PRICE,
    // 漲跌價差
    PRICE_CHANGE,
    // 成交股數
    TRADE_VOLUME,
    // 成交金額
    TRADE_VALUE,
    // 成交筆數
    TRANSACTION_COUNT,
}
