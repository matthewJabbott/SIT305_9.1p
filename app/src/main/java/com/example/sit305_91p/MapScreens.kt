package com.example.sit305_91p

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@Composable
fun ShowAllMapScreen(items: List<Item>, userLat: Double, userLng: Double) {
    var radiusKm by remember { mutableFloatStateOf(10f) }

    val filteredItems = items.filter { item ->
        val results = FloatArray(1)
        android.location.Location.distanceBetween(userLat, userLng, item.latitude, item.longitude, results)
        (results[0] / 1000) <= radiusKm
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Card(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
            Column(modifier = Modifier.padding(8.dp)) {
                Text("Search Radius: ${radiusKm.toInt()} km")
                Slider(
                    value = radiusKm,
                    onValueChange = { radiusKm = it },
                    valueRange = 1f..100f
                )
            }
        }

        val cameraPositionState = rememberCameraPositionState {
            position = CameraPosition.fromLatLngZoom(LatLng(userLat, userLng), 11f)
        }

        GoogleMap(
            modifier = Modifier.weight(1f),
            cameraPositionState = cameraPositionState
        ) {
            filteredItems.forEach { item ->
                Marker(
                    state = MarkerState(position = LatLng(item.latitude, item.longitude)),
                    title = item.name,
                    snippet = "${item.type}: ${item.location}"
                )
            }
        }
    }
}