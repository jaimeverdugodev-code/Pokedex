package com.example.pokedex.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// UserEntity.kt
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val email: String,
    val password: String,
    val role: String // "ADMIN" o "USER"
)