package com.example.assignment2

import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.widget.Button
import android.widget.RatingBar
import android.widget.TextView
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.widget.SwitchCompat
import androidx.appcompat.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {

    private var currentPosition = 0
    private var isDarkMode = false

    private var displayedCars = CarData.cars.toMutableList()

    private lateinit var main: ConstraintLayout

    private lateinit var tvBalance: TextView
    private lateinit var tvCarName: TextView
    private lateinit var tvCarYear: TextView
    private lateinit var tvCarKilometres: TextView
    private lateinit var tvDailyCost: TextView
    private lateinit var tvCarPosition: TextView
    private lateinit var tvFavourites: TextView

    private lateinit var ratingBar: RatingBar
    private lateinit var imgCar: ImageView

    private lateinit var btnFavourite: Button
    private lateinit var btnRent: Button
    private lateinit var switchDarkMode: SwitchCompat

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        main = findViewById(R.id.main)

        tvBalance = findViewById(R.id.tvBalance)
        tvCarName = findViewById(R.id.tvCarName)
        tvCarYear = findViewById(R.id.tvCarYear)
        tvCarKilometres = findViewById(R.id.tvCarKilometres)
        tvDailyCost = findViewById(R.id.tvDailyCost)
        tvCarPosition = findViewById(R.id.tvCarPosition)
        tvFavourites = findViewById(R.id.tvFavourites)

        ratingBar = findViewById(R.id.ratingBar)
        imgCar = findViewById(R.id.imgCar)

        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnSort = findViewById<Button>(R.id.btnSort)
        val btnViewAvailableCars = findViewById<Button>(R.id.btnViewAvailableCars)
        val btnCancelRental = findViewById<Button>(R.id.btnCancelRental)

        btnFavourite = findViewById(R.id.btnFavourite)
        btnRent = findViewById(R.id.btnRent)

        switchDarkMode = findViewById(R.id.switchDarkMode)

        val searchView = findViewById<SearchView>(R.id.searchView)

        displayCar()
        displayBalance()
        displayFavouritesAndRented()
        updateDarkMode()

        btnViewAvailableCars.setOnClickListener {
            val intent = Intent(this, AvailableCarsActivity::class.java)
            intent.putExtra("darkMode", isDarkMode)
            startActivity(intent)
        }

        btnCancelRental.setOnClickListener {
            cancelRental()
        }

        switchDarkMode.setOnCheckedChangeListener { _, checked ->
            isDarkMode = checked
            updateDarkMode()
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {

                val searchText = newText?.lowercase() ?: ""

                displayedCars = CarData.cars.filter {
                    it.name.lowercase().contains(searchText) ||
                            it.model.lowercase().contains(searchText)
                }.toMutableList()

                currentPosition = 0
                displayCar()

                return true
            }
        })

        btnSort.setOnClickListener {

            val popupMenu = PopupMenu(this, btnSort)

            popupMenu.menu.add("Rating: Highest to Lowest")
            popupMenu.menu.add("Year: Newest to Oldest")
            popupMenu.menu.add("Cost: Lowest to Highest")

            popupMenu.setOnMenuItemClickListener { item ->

                when (item.title.toString()) {

                    "Rating: Highest to Lowest" -> {
                        displayedCars.sortByDescending { it.rating }
                    }

                    "Year: Newest to Oldest" -> {
                        displayedCars.sortByDescending { it.year }
                    }

                    "Cost: Lowest to Highest" -> {
                        displayedCars.sortBy { it.dailyCost }
                    }
                }

                currentPosition = 0
                displayCar()

                true
            }

            popupMenu.show()
        }

        btnFavourite.setOnClickListener {

            if (displayedCars.isNotEmpty()) {

                val car = displayedCars[currentPosition]

                if (car.isFavourite) {
                    car.isFavourite = false
                    CarData.favouriteCars.remove(car)
                } else {
                    car.isFavourite = true
                    CarData.favouriteCars.add(car)
                }

                displayCar()
                displayFavouritesAndRented()
            }
        }

        btnNext.setOnClickListener {

            if (displayedCars.isNotEmpty()) {

                currentPosition++

                if (currentPosition >= displayedCars.size) {
                    currentPosition = 0
                }

                displayCar()
            }
        }

        btnRent.setOnClickListener {

            if (displayedCars.isNotEmpty()) {

                val car = displayedCars[currentPosition]

                val intent = Intent(this, RentalActivity::class.java)

                intent.putExtra("car", car)
                intent.putExtra("darkMode", isDarkMode)

                startActivity(intent)
            }
        }
    }

    private fun cancelRental() {

        if (CarData.rentedCars.isEmpty()) {
            Toast.makeText(
                this,
                "No rentals to cancel",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val rentalOptions = CarData.rentedCars.map {
            "${it.car.name} ${it.car.model} - ${it.totalCost} Credits"
        }.toTypedArray()

        AlertDialog.Builder(this)
            .setTitle("Select a Rental to Cancel")
            .setItems(rentalOptions) { _, position ->

                val rental = CarData.rentedCars[position]

                CarData.balance += rental.totalCost

                CarData.rentedCars.removeAt(position)

                if (!CarData.cars.contains(rental.car)) {
                    CarData.cars.add(rental.car)
                }

                displayedCars = CarData.cars.toMutableList()
                currentPosition = 0

                displayCar()
                displayBalance()
                displayFavouritesAndRented()

                Toast.makeText(
                    this,
                    "${rental.car.name} ${rental.car.model} cancelled. ${rental.totalCost} Credits refunded.",
                    Toast.LENGTH_LONG
                ).show()
            }
            .setNegativeButton("Close", null)
            .show()
    }

    private fun displayCar() {

        if (displayedCars.isEmpty()) {

            tvCarName.text = "No Cars Found"
            tvCarYear.text = ""
            tvCarKilometres.text = ""
            tvDailyCost.text = ""
            tvCarPosition.text = "0 / 0"

            ratingBar.rating = 0f
            imgCar.setImageDrawable(null)

            btnFavourite.isEnabled = false
            btnRent.isEnabled = false
            return
        }

        if (currentPosition >= displayedCars.size) {
            currentPosition = 0
        }

        val car = displayedCars[currentPosition]

        imgCar.setImageResource(car.image)

        tvCarName.text = "${car.name} ${car.model}"
        tvCarYear.text = "Year: ${car.year}"
        tvCarKilometres.text = "Kilometres: ${car.kilometres} km"
        tvDailyCost.text = "${car.dailyCost} Credits / Day"

        ratingBar.rating = car.rating

        tvCarPosition.text =
            "${currentPosition + 1} / ${displayedCars.size}"

        btnFavourite.text =
            if (car.isFavourite) "♥ Favourited" else "♡ Favourite"

        btnFavourite.isEnabled = true
        btnRent.isEnabled = true
    }

    private fun displayBalance() {
        tvBalance.text = "Balance: ${CarData.balance} Credits"
    }

    private fun displayFavouritesAndRented() {

        var displayText = "Favourites:\n"

        if (CarData.favouriteCars.isEmpty()) {
            displayText += "None\n"
        } else {
            displayText += CarData.favouriteCars.joinToString(", ") {
                "${it.name} ${it.model}"
            }
            displayText += "\n"
        }

        displayText += "\nRented Cars:\n"

        if (CarData.rentedCars.isEmpty()) {
            displayText += "None"
        } else {
            displayText += CarData.rentedCars.joinToString("\n") {
                "${it.car.name} ${it.car.model} - ${it.totalCost} Credits"
            }
        }

        tvFavourites.text = displayText
    }

    private fun updateDarkMode() {

        if (isDarkMode) {

            main.setBackgroundColor(Color.rgb(35, 35, 35))

            tvBalance.setTextColor(Color.WHITE)
            tvCarName.setTextColor(Color.WHITE)
            tvCarYear.setTextColor(Color.WHITE)
            tvCarKilometres.setTextColor(Color.WHITE)
            tvDailyCost.setTextColor(Color.WHITE)
            tvCarPosition.setTextColor(Color.WHITE)
            tvFavourites.setTextColor(Color.WHITE)

            switchDarkMode.setTextColor(Color.WHITE)
            imgCar.setBackgroundColor(Color.DKGRAY)

        } else {

            main.setBackgroundColor(Color.WHITE)

            tvBalance.setTextColor(Color.BLACK)
            tvCarName.setTextColor(Color.BLACK)
            tvCarYear.setTextColor(Color.BLACK)
            tvCarKilometres.setTextColor(Color.BLACK)
            tvDailyCost.setTextColor(Color.BLACK)
            tvCarPosition.setTextColor(Color.BLACK)
            tvFavourites.setTextColor(Color.BLACK)

            switchDarkMode.setTextColor(Color.BLACK)
            imgCar.setBackgroundColor(Color.LTGRAY)
        }
    }

    override fun onResume() {
        super.onResume()

        if (::tvBalance.isInitialized) {

            displayedCars = CarData.cars.toMutableList()
            currentPosition = 0

            displayCar()
            displayBalance()
            displayFavouritesAndRented()
            updateDarkMode()
        }
    }
}
