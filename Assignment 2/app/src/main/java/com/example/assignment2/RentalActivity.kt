package com.example.assignment2

import android.os.Bundle
import android.graphics.Color
import android.widget.Button
import android.widget.TextView
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class RentalActivity : AppCompatActivity() {

    private var rentalDays = 1
    private var selectedCar: Car? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rental)

        val main = findViewById<ConstraintLayout>(R.id.rentalMain)

        val tvRentalTitle = findViewById<TextView>(R.id.tvRentalTitle)
        val tvRentalBalance = findViewById<TextView>(R.id.tvRentalBalance)
        val tvRentalCarName = findViewById<TextView>(R.id.tvRentalCarName)
        val tvRentalCarDetails = findViewById<TextView>(R.id.tvRentalCarDetails)
        val tvDailyPrice = findViewById<TextView>(R.id.tvDailyPrice)
        val tvDaysLabel = findViewById<TextView>(R.id.tvDaysLabel)
        val tvTotalCost = findViewById<TextView>(R.id.tvTotalCost)

        val imgRentalCar = findViewById<ImageView>(R.id.imgRentalCar)
        val seekDays = findViewById<SeekBar>(R.id.seekDays)

        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        selectedCar = intent.getParcelableExtra<Car>("car")

        val car = selectedCar

        if (car == null) {
            Toast.makeText(this, "Car not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        imgRentalCar.setImageResource(car.image)

        tvRentalTitle.text = "Rent a Car"
        tvRentalBalance.text = "Balance: ${CarData.balance} Credits"
        tvRentalCarName.text = "${car.name} ${car.model}"
        tvRentalCarDetails.text =
            "Year: ${car.year}\nKilometres: ${car.kilometres} km"

        tvDailyPrice.text = "${car.dailyCost} Credits / Day"

        fun updateTotalCost() {
            val total = car.dailyCost * rentalDays

            tvDaysLabel.text = "Rental Duration: $rentalDays Days"
            tvTotalCost.text = "Total Cost: $total Credits"
        }

        seekDays.max = 6
        seekDays.progress = 0

        seekDays.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {

                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    rentalDays = progress + 1
                    updateTotalCost()
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}

                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            }
        )

        updateTotalCost()

        btnSave.setOnClickListener {

            val total = car.dailyCost * rentalDays

            if (total > 400) {
                Toast.makeText(
                    this,
                    "Rental cannot exceed 400 Credits",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (total > CarData.balance) {
                Toast.makeText(
                    this,
                    "Not enough Credits",
                    Toast.LENGTH_SHORT
                ).show()

            } else {
                CarData.balance -= total

                CarData.rentedCars.add(
                    RentalRecord(car, total)
                )

                CarData.cars.remove(car)

                Toast.makeText(
                    this,
                    "Car rented successfully!",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
        }

        btnCancel.setOnClickListener {
            Toast.makeText(
                this,
                "Rental cancelled",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }

        val isDarkMode = intent.getBooleanExtra("darkMode", false)

        if (isDarkMode) {
            main.setBackgroundColor(Color.rgb(35, 35, 35))

            tvRentalTitle.setTextColor(Color.WHITE)
            tvRentalBalance.setTextColor(Color.WHITE)
            tvRentalCarName.setTextColor(Color.WHITE)
            tvRentalCarDetails.setTextColor(Color.WHITE)
            tvDailyPrice.setTextColor(Color.WHITE)
            tvDaysLabel.setTextColor(Color.WHITE)
            tvTotalCost.setTextColor(Color.WHITE)

            imgRentalCar.setBackgroundColor(Color.DKGRAY)

        } else {
            main.setBackgroundColor(Color.WHITE)

            tvRentalTitle.setTextColor(Color.BLACK)
            tvRentalBalance.setTextColor(Color.BLACK)
            tvRentalCarName.setTextColor(Color.BLACK)
            tvRentalCarDetails.setTextColor(Color.BLACK)
            tvDailyPrice.setTextColor(Color.BLACK)
            tvDaysLabel.setTextColor(Color.BLACK)
            tvTotalCost.setTextColor(Color.BLACK)

            imgRentalCar.setBackgroundColor(Color.LTGRAY)
        }
    }
}