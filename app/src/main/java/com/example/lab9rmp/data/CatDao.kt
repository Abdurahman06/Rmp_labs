package com.example.lab9rmp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.lab9rmp.model.Cat

@Dao
interface CatDao {
    @Query("SELECT * FROM cats")
    suspend fun getAllCats(): List<Cat>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCats(cats: List<Cat>)
}
