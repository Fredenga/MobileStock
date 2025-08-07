package com.example.mobilestock.data.remote

import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Query

interface StockApi {

    @GET("query?function=LISTING_STATUS")
    suspend fun getListings(
        @Query("apikey") apikey: String = API_KEY
    ): ResponseBody

    companion object {
        const val API_KEY = "IJOJ14W3CNZ4AP86"
        const val BASE_URL = "https://www.alphavantage.co/"
    }
}