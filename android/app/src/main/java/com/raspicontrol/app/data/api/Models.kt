package com.raspicontrol.app.data.api

data class RelayResponse(
    val relay: String,
    val state: Boolean
)

data class AllStatusResponse(
    val outputs: Map<String, Boolean>,
    val input: Boolean
)

data class SensorResponse(
    val input: String,
    val value: Boolean
)

data class HealthResponse(
    val status: String,
    val message: String
)
