package com.example.assignment3.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.assignment3.database.Catalogue
import com.example.assignment3.database.MovieDatabase
import com.example.assignment3.repository.CatalogueRepository
import kotlinx.coroutines.launch

class CatalogueViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository: CatalogueRepository
    val allCatalogue: LiveData<List<Catalogue>>

    init {
        val catalogueDao =
            MovieDatabase.getDatabase(application).catalogueDao()

        repository = CatalogueRepository(catalogueDao)
        allCatalogue = repository.allCatalogue
    }

    fun insertSampleCatalogue(catalogueList: List<Catalogue>) {
        viewModelScope.launch {
            repository.insertSampleCatalogue(catalogueList)
        }
    }
}
