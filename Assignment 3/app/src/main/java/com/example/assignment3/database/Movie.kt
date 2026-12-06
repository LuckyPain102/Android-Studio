package com.example.assignment3.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class Movie(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,
    val type: String,
    val genre: String,
    val releaseYear: Int,
    val status: String,
    val rating: Float,
    val notes: String,
    val imageUri: String? = null
)
