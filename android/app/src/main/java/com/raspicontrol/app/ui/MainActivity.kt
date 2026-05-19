package com.raspicontrol.app.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.raspicontrol.app.ui.screens.MainScreen
import com.raspicontrol.app.ui.theme.RaspiControlTheme
import com.raspicontrol.app.ui.viewmodel.DeviceViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RaspiControlTheme {
                MainScreen(viewModel = viewModel())
            }
        }
    }
}
