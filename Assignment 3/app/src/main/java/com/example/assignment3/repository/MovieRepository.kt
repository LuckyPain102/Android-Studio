package com.example.assignment3.repository

import androidx.lifecycle.LiveData
import com.example.assignment3.database.Movie
import com.example.assignment3.database.MovieDao

class MovieRepository(private val movieDao: MovieDao) {

    val allMovies: LiveData<List<Movie>> = movieDao.getAllMovies()

    val totalMovies: LiveData<Int> = movieDao.getTotalMovies()

    val completedMovies: LiveData<Int> = movieDao.getCompletedMovies()

    suspend fun insert(movie: Movie) {
        movieDao.insertMovie(movie)
    }

    suspend fun update(movie: Movie) {
        movieDao.updateMovie(movie)
    }

    suspend fun delete(movie: Movie) {
        movieDao.deleteMovie(movie)
    }

    suspend fun insertSampleMovies(movies: List<Movie>) {
        for (movie in movies) {
            val exists = movieDao.checkMovieExists(movie.title)

            if (exists == 0) {
                movieDao.insertMovie(movie)
            }
        }
    }

    suspend fun addFromCatalogue(movie: Movie): Boolean {
        val exists = movieDao.checkMovieExists(movie.title)

        if (exists > 0) {
            return false
        }

        movieDao.insertMovie(movie)
        return true
    }
}
