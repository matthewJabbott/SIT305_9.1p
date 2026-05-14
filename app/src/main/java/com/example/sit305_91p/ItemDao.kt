package com.example.sit305_91p

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Query("SELECT * FROM items_table WHERE category = :category OR :category = 'All' ORDER BY timestamp DESC")
    fun getItemsByCategory(category: String): Flow<List<Item>>

    @Query("SELECT * FROM items_table")
    fun getAllItems(): Flow<List<Item>>

    @Insert
    suspend fun insert(item: Item)

    @Delete
    suspend fun delete(item: Item)
}
