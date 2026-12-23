package com.wuxuanan.interviewstockboardxml.data

import com.wuxuanan.interviewstockboardxml.dataClasses.BwibbuData
import com.wuxuanan.interviewstockboardxml.dataClasses.StockAvgAllData
import com.wuxuanan.interviewstockboardxml.dataClasses.StockDayAllData
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory.create
import retrofit2.http.GET

interface StockApiService {
    @GET("exchangeReport/BWIBBU_ALL")
    suspend fun fetchExchangeReportAll(): List<BwibbuData>

    @GET("exchangeReport/STOCK_DAY_AVG_ALL")
    suspend fun fetchExchangeReportAvgAll(): List<StockAvgAllData>

    @GET("exchangeReport/STOCK_DAY_ALL")
    suspend fun fetchExchangeReportDayAll(): List<StockDayAllData>
}



val stockApiService: StockApiService = Retrofit.Builder()
    .addConverterFactory(create())
    .baseUrl("https://openapi.twse.com.tw/v1/")
    .build()
    .create(StockApiService::class.java)
