package com.example.assignment3.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface MovieDao {

    @Insert
    suspend fun insertMovie(movie: Movie)

    @Query("SELECT * FROM movies ORDER BY id DESC")
    fun getAllMovies(): LiveData<List<Movie>>

    @Update
    suspend fun updateMovie(movie: Movie)

    @Delete
    suspend fun deleteMovie(movie: Movie)

    @Query("SELECT COUNT(*) FROM movies WHERE title = :title")
    suspend fun checkMovieExists(title: String): Int

    @Query("SELECT COUNT(*) FROM movies")
    fun getTotalMovies(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM movies WHERE status = 'Completed'")
    fun getCompletedMovies(): LiveData<Int>
}
