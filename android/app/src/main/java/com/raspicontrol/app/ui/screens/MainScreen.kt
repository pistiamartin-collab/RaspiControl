package com.raspicontrol.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.raspicontrol.app.R
import com.raspicontrol.app.ui.viewmodel.DeviceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: DeviceViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()
    var showSettings by remember { mutableStateOf(false) }
    var serverUrl by remember { mutableStateOf("http://192.168.100.96:5000") }

    if (showSettings) {
        SettingsDialog(
            serverUrl = serverUrl,
            onUrlChange = { serverUrl = it },
            onConnect = {
                viewModel.setServerUrl(serverUrl)
                viewModel.connectToServer()
                showSettings = false
            },
            onDismiss = { showSettings = false }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("RaspiControl") },
                actions = {
                    IconButton(onClick = { showSettings = true }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Connection Status
            ConnectionStatus(state.isConnected)

            state.errorMessage?.let { errorMsg ->
                Text(
                    text = errorMsg,
                    color = Color.Red,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFEBEE), RoundedCornerShape(8.dp))
                        .padding(12.dp)
                )
            }

            // Sensor Status
            SensorIndicator(state.sensorInput)

            Spacer(modifier = Modifier.height(16.dp))

            // Control Buttons
            Text("Salidas", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            RelayButton(
                label = stringResource(R.string.relay1),
                state = state.relay1,
                onClick = { viewModel.toggleRelay("relay1") }
            )

            RelayButton(
                label = stringResource(R.string.relay2),
                state = state.relay2,
                onClick = { viewModel.toggleRelay("relay2") }
            )

            RelayButton(
                label = stringResource(R.string.relay3),
                state = state.relay3,
                onClick = { viewModel.toggleRelay("relay3") }
            )

            RelayButton(
                label = stringResource(R.string.relay4),
                state = state.relay4,
                onClick = { viewModel.toggleRelay("relay4") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.pollStatus() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Actualizar Estado")
            }
        }
    }
}

@Composable
fun RelayButton(label: String, state: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (state) Color(0xFF4CAF50) else Color(0xFFB0BEC5)
        )
    ) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Composable
fun SensorIndicator(isActive: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Entrada (Sensor)", fontWeight = FontWeight.Bold)

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color = if (isActive) Color(0xFF4CAF50) else Color(0xFFEF5350),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (isActive) "ACTIVO" else "INACTIVO",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ConnectionStatus(isConnected: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = if (isConnected) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                shape = RoundedCornerShape(8.dp)
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(
                    color = if (isConnected) Color(0xFF4CAF50) else Color(0xFFEF5350),
                    shape = CircleShape
                )
        )
        Text(
            text = if (isConnected) "Conectado" else "Desconectado",
            fontWeight = FontWeight.Bold
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsDialog(
    serverUrl: String,
    onUrlChange: (String) -> Unit,
    onConnect: () -> Unit,
    onDismiss: () -> Unit
) {
    var urlInput by remember { mutableStateOf(serverUrl) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.settings)) },
        text = {
            Column {
                Text(stringResource(R.string.server_url))
                OutlinedTextField(
                    value = urlInput,
                    onValueChange = { urlInput = it },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onUrlChange(urlInput)
                    onConnect()
                }
            ) {
                Text(stringResource(R.string.connect))
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
