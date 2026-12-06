package com.example.assignment3.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.assignment3.database.Movie
import com.example.assignment3.database.MovieDatabase
import com.example.assignment3.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MovieRepository

    val allMovies: LiveData<List<Movie>>
    val totalMovies: LiveData<Int>
    val completedMovies: LiveData<Int>

    init {
        val movieDao = MovieDatabase.getDatabase(application).movieDao()

        repository = MovieRepository(movieDao)

        allMovies = repository.allMovies
        totalMovies = repository.totalMovies
        completedMovies = repository.completedMovies
    }

    fun insert(movie: Movie) {
        viewModelScope.launch {
            repository.insert(movie)
        }
    }

    fun update(movie: Movie) {
        viewModelScope.launch {
            repository.update(movie)
        }
    }

    fun delete(movie: Movie) {
        viewModelScope.launch {
            repository.delete(movie)
        }
    }

    fun addFromCatalogue(movie: Movie, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val added = repository.addFromCatalogue(movie)
            onResult(added)
        }
    }
}
