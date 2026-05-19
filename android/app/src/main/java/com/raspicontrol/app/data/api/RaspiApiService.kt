package com.raspicontrol.app.data.api

import retrofit2.http.*

interface RaspiApiService {
    
    @GET("/api/health")
    suspend fun healthCheck(): HealthResponse
    
    @GET("/api/outputs")
    suspend fun getAllOutputs(): Map<String, Boolean>
    
    @GET("/api/outputs/{relay_name}")
    suspend fun getOutput(@Path("relay_name") relayName: String): RelayResponse
    
    @POST("/api/outputs/{relay_name}")
    suspend fun setOutput(
        @Path("relay_name") relayName: String,
        @Body body: SetOutputRequest
    ): RelayResponse
    
    @GET("/api/input")
    suspend fun readInput(): SensorResponse
    
    @GET("/api/all")
    suspend fun getAllStatus(): AllStatusResponse
}

data class SetOutputRequest(val state: Boolean)
