package com.example.sit305_91p

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.location.LocationServices
import com.google.android.libraries.places.api.Places

class MainActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: com.google.android.gms.location.FusedLocationProviderClient

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == false) {
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!Places.isInitialized()) {
            Places.initialize(applicationContext, "AIzaSyAna_ib7OjVnRrZClbvRmk0svXFC5Q2cPA")
        }

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        requestPermissionLauncher.launch(
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
        )

        setContent {
            val navController = rememberNavController()
            val viewModel: ItemViewModel = viewModel()

            val items by viewModel.items.collectAsState(initial = emptyList())
            val selectedCat by viewModel.selectedCategory.collectAsState()
            val categories = listOf("All", "Electronics", "Pets", "Wallets", "Other")

            NavHost(navController = navController, startDestination = "home") {

                composable("home") {
                    HomeScreen(
                        onCreateAdvertClick = { navController.navigate("addItem") },
                        onShowListClick = { navController.navigate("itemList") },
                        onShowMapClick = { navController.navigate("mapView") }
                    )
                }

                composable("addItem") {
                    AddItemScreen(
                        fusedLocationClient = fusedLocationClient,
                        // FIX: Added 'date' argument (5th argument) to the lambda.
                        // It must match the order defined in AddItemScreen.kt
                        onSave = { name, phone, desc, loc, date, lat, lng, cat, type, uri ->

                            viewModel.addItem(Item(
                                name = name,
                                phone = phone,
                                description = desc,
                                date = date, // Use the date string passed from AddItemScreen
                                location = loc,
                                latitude = lat,
                                longitude = lng,
                                type = type,
                                category = cat,
                                imageUri = uri?.toString()
                            ))
                            navController.popBackStack()
                        }
                    )
                }

                composable("itemList") {
                    ItemListScreen(
                        items = items,
                        categories = categories,
                        selectedCategory = selectedCat,
                        onCategorySelected = { viewModel.setCategory(it) },
                        onAddClick = { navController.navigate("addItem") },
                        onShowMapClick = { navController.navigate("mapView") },
                        onItemClick = { /* Detail View */ }
                    )
                }

                composable("mapView") {
                    val allItems by viewModel.allItems.collectAsState(initial = emptyList())
                    ShowAllMapScreen(items = allItems, userLat = -37.8136, userLng = 144.9631)
                }
            }
        }
    }
}