package com.example.assignment3

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.assignment3.database.Movie
import com.example.assignment3.viewmodel.MovieViewModel
import android.net.Uri
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import android.content.Intent
class AddEditActivity : AppCompatActivity() {

    private lateinit var movieViewModel: MovieViewModel
    private lateinit var imgPoster: ImageView
    private var selectedImageUri: Uri? = null

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )

                selectedImageUri = uri
                imgPoster.setImageURI(uri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        imgPoster = findViewById(R.id.imgPoster)

        val btnChooseImage = findViewById<Button>(R.id.btnChooseImage)

        btnChooseImage.setOnClickListener {
            imagePicker.launch(arrayOf("image/*"))
        }

        movieViewModel = ViewModelProvider(this)[MovieViewModel::class.java]

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etGenre = findViewById<EditText>(R.id.etGenre)
        val etYear = findViewById<EditText>(R.id.etYear)
        val etNotes = findViewById<EditText>(R.id.etNotes)

        val spType = findViewById<Spinner>(R.id.spType)
        val spStatus = findViewById<Spinner>(R.id.spStatus)

        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)

        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val typeOptions = arrayOf("Movie", "Anime", "TV Show")
        val typeAdapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            typeOptions
        )
        typeAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spType.adapter = typeAdapter

        val statusOptions = arrayOf(
            "Plan to Watch",
            "Watching",
            "Completed"
        )
        val statusAdapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            statusOptions
        )
        statusAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spStatus.adapter = statusAdapter

        val movieId = intent.getIntExtra("MOVIE_ID", -1)

        if (movieId != -1) {

            val savedImage = intent.getStringExtra("MOVIE_IMAGE_URI")

            if (savedImage != null) {
                selectedImageUri = Uri.parse(savedImage)
                imgPoster.setImageURI(selectedImageUri)
            }

            etTitle.setText(intent.getStringExtra("MOVIE_TITLE") ?: "")
            etGenre.setText(intent.getStringExtra("MOVIE_GENRE") ?: "")
            etYear.setText(
                intent.getIntExtra("MOVIE_YEAR", 0).toString()
            )
            etNotes.setText(intent.getStringExtra("MOVIE_NOTES") ?: "")

            val type = intent.getStringExtra("MOVIE_TYPE")
            val typePosition = typeOptions.indexOf(type)

            if (typePosition >= 0) {
                spType.setSelection(typePosition)
            }

            val status = intent.getStringExtra("MOVIE_STATUS")
            val statusPosition = statusOptions.indexOf(status)

            if (statusPosition >= 0) {
                spStatus.setSelection(statusPosition)
            }

            ratingBar.rating = intent.getFloatExtra("MOVIE_RATING", 0f)
        }

        btnBack.setOnClickListener {
            finish()
        }

        btnSave.setOnClickListener {

            val title = etTitle.text.toString().trim()
            val yearText = etYear.text.toString().trim()

            if (title.isEmpty()) {
                etTitle.error = "Please enter a title"
                return@setOnClickListener
            }

            val year = yearText.toIntOrNull()

            if (year == null) {
                etYear.error = "Please enter a valid year"
                return@setOnClickListener
            }

            val movie = Movie(
                id = if (movieId == -1) 0 else movieId,
                title = title,
                type = spType.selectedItem.toString(),
                genre = etGenre.text.toString().trim(),
                releaseYear = year,
                status = spStatus.selectedItem.toString(),
                rating = ratingBar.rating,
                notes = etNotes.text.toString().trim(),
                imageUri = selectedImageUri?.toString()
            )

            if (movieId == -1) {

                movieViewModel.insert(movie)

                Toast.makeText(
                    this,
                    "Title added",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                movieViewModel.update(movie)

                Toast.makeText(
                    this,
                    "Title updated",
                    Toast.LENGTH_SHORT
                ).show()
            }

            finish()
        }
    }
}
