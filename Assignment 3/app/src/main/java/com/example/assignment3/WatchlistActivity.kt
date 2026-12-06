package com.example.assignment3

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment3.adapter.MovieAdapter
import com.example.assignment3.viewmodel.MovieViewModel

class WatchlistActivity : AppCompatActivity() {

    private lateinit var movieViewModel: MovieViewModel
    private lateinit var movieAdapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_watchlist)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewMovies)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        val spStatusFilter = findViewById<Spinner>(R.id.spStatusFilter)


        movieViewModel = ViewModelProvider(this)[MovieViewModel::class.java]

        val filterOptions = arrayOf(
            "All",
            "Plan to Watch",
            "Watching",
            "Completed"
        )

        val filterAdapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            filterOptions
        )

        filterAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spStatusFilter.adapter = filterAdapter

        movieAdapter = MovieAdapter(
            onEditClick = { movie ->
                val intent = Intent(this, AddEditActivity::class.java)

                intent.putExtra("MOVIE_ID", movie.id)
                intent.putExtra("MOVIE_TITLE", movie.title)
                intent.putExtra("MOVIE_TYPE", movie.type)
                intent.putExtra("MOVIE_GENRE", movie.genre)
                intent.putExtra("MOVIE_YEAR", movie.releaseYear)
                intent.putExtra("MOVIE_STATUS", movie.status)
                intent.putExtra("MOVIE_RATING", movie.rating)
                intent.putExtra("MOVIE_NOTES", movie.notes)
                intent.putExtra("MOVIE_IMAGE_URI", movie.imageUri)

                startActivity(intent)
            },

            onDeleteClick = { movie ->
                movieViewModel.delete(movie)

                Toast.makeText(
                    this,
                    "${movie.title} deleted",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = movieAdapter

        movieViewModel.allMovies.observe(this) { movies ->
            movieAdapter.setMovies(movies)

            movieAdapter.filterMovies(
                etSearch.text.toString(),
                spStatusFilter.selectedItem.toString()
            )
        }

        etSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                movieAdapter.filterMovies(
                    s.toString(),
                    spStatusFilter.selectedItem.toString()
                )
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        spStatusFilter.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    movieAdapter.filterMovies(
                        etSearch.text.toString(),
                        spStatusFilter.selectedItem.toString()
                    )
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) {
                }
            }

        btnAdd.setOnClickListener {
            val intent = Intent(this, AddEditActivity::class.java)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
