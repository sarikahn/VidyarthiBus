package com.vidyarthibus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vidyarthibus.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrowdMeterScreen(
    routeId: String,
    onReportClick: () -> Unit,
    onSharedAuto: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Crowd Meter", color = GoldenYellow, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Back", tint = GoldenYellow)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepBlue)
            )
        },
        containerColor = DeepBlue
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Route: $routeId", color = White, fontSize = 18.sp)
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = onReportClick,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GoldenYellow)
            ) {
                Text("Report Crowd Status", color = DeepBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(Modifier.height(12.dp))
            OutlinedButton(
                onClick = onSharedAuto,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Shared Auto Contacts", color = GoldenYellow)
            }
        }
    }
}
