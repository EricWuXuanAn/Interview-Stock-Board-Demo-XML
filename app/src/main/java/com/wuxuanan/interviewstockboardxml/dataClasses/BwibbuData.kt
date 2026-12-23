@file:Suppress("SpellCheckingInspection")

package com.wuxuanan.interviewstockboardxml.dataClasses

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class BwibbuData(
    @SerializedName("Date")
    val date: String,
    @SerializedName("Code")
    val code: String,
    @SerializedName("Name")
    val name: String,
    // 本益比
    @SerializedName("PEratio")
    val prRatio: String,
    // 殖利率
    @SerializedName("DividendYield")
    val dividendYield: String,
    // 股價淨值比
    @SerializedName("PBratio")
    val pbRatio: String,
)
