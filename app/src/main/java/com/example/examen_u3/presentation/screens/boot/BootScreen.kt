package com.example.examen_u3.presentation.screens.boot

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.examen_u3.presentation.navigation.Screen
import com.example.examen_u3.presentation.theme.TerminalGreen

@Composable
fun BootScreen(
    navController: NavController,
    viewModel: BootViewModel = viewModel()
) {
    val isBooted by viewModel.isBooted.collectAsState()

    LaunchedEffect(isBooted) {
        if (isBooted) {
            navController.navigate(Screen.Conveyor.route) {
                popUpTo(Screen.Boot.route) { inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "FÁBRICA DE MIJANBOTS",
                fontFamily = FontFamily.Monospace,
                fontSize = 32.sp,
                color = TerminalGreen,
                letterSpacing = 4.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "TERMINAL v1.0",
                fontFamily = FontFamily.Monospace,
                fontSize = 16.sp,
                color = TerminalGreen.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = "INICIANDO SISTEMA...",
                fontFamily = FontFamily.Monospace,
                fontSize = 14.sp,
                color = TerminalGreen
            )
        }
    }
}
