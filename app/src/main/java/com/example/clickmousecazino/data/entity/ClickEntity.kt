package com.example.clickmousecazino.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ClickEntity(
    @PrimaryKey val id: Int = 0,
    val clicks: Int,
    val level: Int
)