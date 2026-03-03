package com.example.clickmousecazino.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.clickmousecazino.data.entity.ClickEntity

@Dao
interface ClickDao {
     @Query("SELECT * FROM ClickEntity WHERE id = 0")
     suspend fun getData(): ClickEntity?

     @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
     suspend fun saveData(entity: ClickEntity)
}