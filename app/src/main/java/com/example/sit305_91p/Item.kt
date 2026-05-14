package com.example.sit305_91p

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items_table")
data class Item(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val phone: String,
    val description: String,
    val date: String,
    val location: String,
    val latitude: Double,
    val longitude: Double,
    val type: String,
    val category: String,
    val imageUri: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)