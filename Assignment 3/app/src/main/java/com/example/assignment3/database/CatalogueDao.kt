package com.example.assignment3.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CatalogueDao {

    @Insert
    suspend fun insertCatalogue(catalogue: Catalogue)

    @Query("SELECT * FROM catalogue ORDER BY title ASC")
    fun getAllCatalogue(): LiveData<List<Catalogue>>

    @Query("SELECT COUNT(*) FROM catalogue")
    suspend fun getCatalogueCount(): Int

    @Query("SELECT COUNT(*) FROM catalogue WHERE title = :title")
    suspend fun checkCatalogueExists(title: String): Int
}
