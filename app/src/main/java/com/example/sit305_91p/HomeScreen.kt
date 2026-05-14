package com.example.sit305_91p

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onCreateAdvertClick: () -> Unit,
    onShowListClick: () -> Unit,
    onShowMapClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onCreateAdvertClick,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.Gray)
        ) {
            Text("CREATE A NEW ADVERT")
        }

        Button(
            onClick = onShowListClick,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.Gray)
        ) {
            Text("SHOW ALL LOST & FOUND ITEMS")
        }

        Button(
            onClick = onShowMapClick,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.Gray)
        ) {
            Text("SHOW ON MAP")
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}