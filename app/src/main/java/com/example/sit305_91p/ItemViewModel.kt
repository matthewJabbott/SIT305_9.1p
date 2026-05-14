package com.example.sit305_91p

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ItemViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = ItemDatabase.getDatabase(application).itemDao()
    private val _searchRadius = MutableStateFlow(10.0) // Default 10km
    val searchRadius: StateFlow<Double> = _searchRadius

    val allItems: Flow<List<Item>> = dao.getAllItems()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory

    val items: Flow<List<Item>> = _selectedCategory.flatMapLatest { category ->
        dao.getItemsByCategory(category)
    }

    fun getItemsWithinRadius(userLat: Double, userLng: Double, radiusKm: Double): Flow<List<Item>> {
        return allItems.map { list ->
            list.filter { item ->
                val results = FloatArray(1)
                android.location.Location.distanceBetween(
                    userLat, userLng, item.latitude, item.longitude, results
                )
                (results[0] / 1000) <= radiusKm // Convert meters to km
            }
        }
    }

    fun setRadius(radius: Double) {
        _searchRadius.value = radius
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun addItem(item: Item) {
        viewModelScope.launch { dao.insert(item) }
    }

    fun removeItem(item: Item) {
        viewModelScope.launch { dao.delete(item) }
    }
}