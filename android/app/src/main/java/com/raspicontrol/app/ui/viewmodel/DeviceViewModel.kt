package com.raspicontrol.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raspicontrol.app.data.api.ApiClient
import com.raspicontrol.app.data.api.SetOutputRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class DeviceState(
    val relay1: Boolean = false,
    val relay2: Boolean = false,
    val relay3: Boolean = false,
    val relay4: Boolean = false,
    val sensorInput: Boolean = false,
    val isConnected: Boolean = false,
    val errorMessage: String? = null
)

class DeviceViewModel : ViewModel() {
    private val _state = MutableStateFlow(DeviceState())
    val state: StateFlow<DeviceState> = _state

    private fun getApi() = ApiClient.getApiService()

    fun setServerUrl(url: String) {
        ApiClient.setBaseUrl(url)
    }

    fun connectToServer() {
        viewModelScope.launch {
            try {
                val health = getApi().healthCheck()
                val status = getApi().getAllStatus()

                _state.value = _state.value.copy(
                    relay1 = status.outputs["relay1"] ?: false,
                    relay2 = status.outputs["relay2"] ?: false,
                    relay3 = status.outputs["relay3"] ?: false,
                    relay4 = status.outputs["relay4"] ?: false,
                    sensorInput = status.input,
                    isConnected = true,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isConnected = false,
                    errorMessage = "Error: ${e.message}"
                )
            }
        }
    }

    fun toggleRelay(relayName: String) {
        viewModelScope.launch {
            try {
                val currentState = when (relayName) {
                    "relay1" -> _state.value.relay1
                    "relay2" -> _state.value.relay2
                    "relay3" -> _state.value.relay3
                    "relay4" -> _state.value.relay4
                    else -> return@launch
                }

                val response = getApi().setOutput(relayName, SetOutputRequest(!currentState))

                _state.value = when (relayName) {
                    "relay1" -> _state.value.copy(relay1 = response.state)
                    "relay2" -> _state.value.copy(relay2 = response.state)
                    "relay3" -> _state.value.copy(relay3 = response.state)
                    "relay4" -> _state.value.copy(relay4 = response.state)
                    else -> _state.value
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    errorMessage = "Error toggling relay: ${e.message}"
                )
            }
        }
    }

    fun readSensor() {
        viewModelScope.launch {
            try {
                val sensor = getApi().readInput()
                _state.value = _state.value.copy(sensorInput = sensor.value)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    errorMessage = "Error reading sensor: ${e.message}"
                )
            }
        }
    }

    fun pollStatus() {
        viewModelScope.launch {
            try {
                val status = getApi().getAllStatus()
                _state.value = _state.value.copy(
                    relay1 = status.outputs["relay1"] ?: false,
                    relay2 = status.outputs["relay2"] ?: false,
                    relay3 = status.outputs["relay3"] ?: false,
                    relay4 = status.outputs["relay4"] ?: false,
                    sensorInput = status.input
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    errorMessage = "Error polling status: ${e.message}"
                )
            }
        }
    }
}
