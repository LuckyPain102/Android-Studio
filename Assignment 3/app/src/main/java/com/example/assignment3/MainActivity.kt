package com.example.assignment3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.assignment3.viewmodel.MovieViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var movieViewModel: MovieViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        movieViewModel =
            ViewModelProvider(this)[MovieViewModel::class.java]

        val tvTotalTitles = findViewById<TextView>(R.id.tvTotalTitles)
        val tvCompleted = findViewById<TextView>(R.id.tvCompleted)

        val btnAddMovie = findViewById<Button>(R.id.btnAddMovie)
        val btnWatchlist = findViewById<Button>(R.id.btnWatchlist)
        val btnBrowseCatalogue = findViewById<Button>(R.id.btnBrowseCatalogue)

        movieViewModel.totalMovies.observe(this) {
            tvTotalTitles.text = it.toString()
        }

        movieViewModel.completedMovies.observe(this) {
            tvCompleted.text = it.toString()
        }

        btnAddMovie.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }

        btnWatchlist.setOnClickListener {
            startActivity(Intent(this, WatchlistActivity::class.java))
        }

        btnBrowseCatalogue.setOnClickListener {
            startActivity(Intent(this, CatalogueActivity::class.java))
        }
    }
}
