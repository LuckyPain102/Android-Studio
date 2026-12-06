package com.example.assignment3.repository

import androidx.lifecycle.LiveData
import com.example.assignment3.database.Catalogue
import com.example.assignment3.database.CatalogueDao

class CatalogueRepository(private val catalogueDao: CatalogueDao) {

    val allCatalogue: LiveData<List<Catalogue>> =
        catalogueDao.getAllCatalogue()

    suspend fun insert(catalogue: Catalogue) {
        catalogueDao.insertCatalogue(catalogue)
    }

    suspend fun insertSampleCatalogue(catalogueList: List<Catalogue>) {
        if (catalogueDao.getCatalogueCount() == 0) {
            for (catalogue in catalogueList) {
                catalogueDao.insertCatalogue(catalogue)
            }
        }
    }
}
