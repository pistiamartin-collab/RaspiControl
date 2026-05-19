package com.raspicontrol.app.data.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private var baseUrl = "http://192.168.1.100:5000"
    private var apiService: RaspiApiService? = null
    
    fun setBaseUrl(url: String) {
        baseUrl = url
        apiService = null  // Reset to create new client with new URL
    }
    
    fun getApiService(): RaspiApiService {
        if (apiService == null) {
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            
            val httpClient = OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build()
            
            val retrofit = Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(httpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            
            apiService = retrofit.create(RaspiApiService::class.java)
        }
        return apiService!!
    }
}
