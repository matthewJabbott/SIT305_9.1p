package com.example.sit305_91p

import android.annotation.SuppressLint
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode

@SuppressLint("MissingPermission")
@Composable
fun AddItemScreen(
    fusedLocationClient: FusedLocationProviderClient,
    onSave: (String, String, String, String, String, Double, Double, String, String, Uri?) -> Unit
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var locationName by remember { mutableStateOf("") }
    var lat by remember { mutableDoubleStateOf(0.0) }
    var lng by remember { mutableDoubleStateOf(0.0) }
    var category by remember { mutableStateOf("Electronics") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var type by remember { mutableStateOf("Lost") }


    val autocompleteLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            val intent = result.data
            val place = Autocomplete.getPlaceFromIntent(intent)
            place?.latLng?.let {
                // This saves the coordinates so the map can find it later
                lat = it.latitude
                lng = it.longitude
                // This sets the label you see on the screen
                locationName = place.name ?: "Unknown Location"
            }
        }
    }

    fun openSearch() {
        val fields = listOf(Place.Field.ID, Place.Field.NAME, Place.Field.LAT_LNG)
        val intent = Autocomplete.IntentBuilder(AutocompleteActivityMode.OVERLAY, fields)
            .build(context)
        autocompleteLauncher.launch(intent)
    }

    Column(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("Create a new advert", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(bottom = 8.dp))

        // Post Type
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, modifier = Modifier.padding(vertical = 8.dp)) {
            Text("Post type: ", modifier = Modifier.padding(end = 8.dp))
            RadioButton(selected = type == "Lost", onClick = { type = "Lost" })
            Text("Lost")
            Spacer(Modifier.width(16.dp))
            RadioButton(selected = type == "Found", onClick = { type = "Found" })
            Text("Found")
        }

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name:") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone:") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description:") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date (DD/MM/YYYY):") }, modifier = Modifier.fillMaxWidth())



        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = locationName,
            onValueChange = { locationName = it },
            label = { Text("Location (Tap to Search)") },
            modifier = Modifier.fillMaxWidth().clickable { openSearch() }, // <--- CLICKABLE HERE
            trailingIcon = {
                Icon(Icons.Default.LocationOn, contentDescription = "Search Location")
            }
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = @androidx.annotation.RequiresPermission(allOf = [android.Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION]) {
                fusedLocationClient.lastLocation.addOnSuccessListener { loc ->
                    loc?.let {
                        lat = it.latitude
                        lng = it.longitude
                        locationName = "Current Location (GPS)"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("GET CURRENT LOCATION")
        }


        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val finalDate = if(date.isNotEmpty()) date else java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault()).format(java.util.Date())
                onSave(name, phone, description, locationName, finalDate, lat, lng, category, type, imageUri)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = name.isNotEmpty() && locationName.isNotEmpty()
        ) {
            Text("SAVE")
        }
    }
}