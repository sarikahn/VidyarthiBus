package com.vidyarthibus.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vidyarthibus.data.model.RouteData
import com.vidyarthibus.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onRouteSelected: (String) -> Unit,
    onSharedAutoClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Vidyarthi-Bus",
                        fontWeight = FontWeight.Bold,
                        color = GoldenYellow,
                        fontSize = 20.sp)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepBlue)
            )
        },
        containerColor = DeepBlue
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Select your bus route",
                    color = GoldenYellow,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
            }
            items(RouteData.routes) { route ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onRouteSelected(route.routeId) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MidBlue)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Route ${route.routeNumber}",
                            color = GoldenYellow,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp)
                        Text(route.routeName,
                            color = White,
                            fontSize = 14.sp)
                    }
                }
            }
            item {
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = onSharedAutoClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = GoldenYellow)
                ) {
                    Text("Shared Auto Contacts",
                        color = DeepBlue,
                        fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
