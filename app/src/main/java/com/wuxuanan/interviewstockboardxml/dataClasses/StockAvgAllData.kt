package com.wuxuanan.interviewstockboardxml.dataClasses

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class StockAvgAllData(
    @SerializedName("Date")
    val date: String,
    @SerializedName("Code")
    val code: String,
    @SerializedName("Name")
    val name: String,
    @SerializedName("ClosingPrice")
    val closingPrice: String,
    @SerializedName("MonthlyAveragePrice")
    val monthlyAveragePrice: String
)
