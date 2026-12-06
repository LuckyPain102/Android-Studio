package com.example.assignment3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment3.adapter.CatalogueAdapter
import com.example.assignment3.database.CatalogueData
import com.example.assignment3.database.Movie
import com.example.assignment3.viewmodel.CatalogueViewModel
import com.example.assignment3.viewmodel.MovieViewModel

class CatalogueActivity : AppCompatActivity() {

    private lateinit var catalogueViewModel: CatalogueViewModel
    private lateinit var movieViewModel: MovieViewModel
    private lateinit var catalogueAdapter: CatalogueAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogue)

        val recyclerView = findViewById<RecyclerView>(
            R.id.recyclerViewCatalogue
        )

        val etSearch = findViewById<EditText>(
            R.id.etCatalogueSearch
        )

        val btnBack = findViewById<Button>(
            R.id.btnCatalogueBack
        )

        catalogueViewModel =
            ViewModelProvider(this)[CatalogueViewModel::class.java]

        movieViewModel =
            ViewModelProvider(this)[MovieViewModel::class.java]

        catalogueAdapter = CatalogueAdapter { catalogue ->

            val movie = Movie(
                title = catalogue.title,
                type = catalogue.type,
                genre = catalogue.genre,
                releaseYear = catalogue.releaseYear,
                status = "Plan to Watch",
                rating = 0f,
                notes = catalogue.description,
                imageUri = "android.resource://$packageName/drawable/${catalogue.imageName}"
            )

            movieViewModel.addFromCatalogue(movie) { added ->
                if (added) {
                    Toast.makeText(
                        this,
                        "${catalogue.title} added to watchlist",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        this,
                        "${catalogue.title} is already in your watchlist",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            Toast.makeText(
                this,
                "${catalogue.title} added to watchlist",
                Toast.LENGTH_SHORT
            ).show()
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = catalogueAdapter

        catalogueViewModel.allCatalogue.observe(this) { catalogue ->
            catalogueAdapter.setCatalogue(catalogue)
        }

        catalogueViewModel.insertSampleCatalogue(CatalogueData.movies)

        btnBack.setOnClickListener {
            finish()
        }

        etSearch.addTextChangedListener(object :
            android.text.TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                val query = s.toString()

                catalogueViewModel.allCatalogue.value?.let { catalogue ->
                    catalogueAdapter.setCatalogue(
                        catalogue.filter {
                            it.title.contains(query, ignoreCase = true) ||
                                    it.genre.contains(query, ignoreCase = true) ||
                                    it.type.contains(query, ignoreCase = true)
                        }
                    )
                }
            }

            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }
}
