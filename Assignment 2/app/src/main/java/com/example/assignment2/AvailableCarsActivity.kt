package com.example.assignment2

import android.os.Bundle
import android.widget.ListView
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class AvailableCarsActivity : AppCompatActivity() {

    private var isDarkMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_available_cars)

        isDarkMode = intent.getBooleanExtra("darkMode", false)

        val lvAvailableCars = findViewById<ListView>(R.id.lvAvailableCars)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val availableCars = CarData.cars

        val adapter = object : BaseAdapter() {

            override fun getCount(): Int = availableCars.size

            override fun getItem(position: Int): Any = availableCars[position]

            override fun getItemId(position: Int): Long = position.toLong()

            override fun getView(
                position: Int,
                convertView: View?,
                parent: ViewGroup?
            ): View {

                val view = convertView ?: layoutInflater.inflate(
                    R.layout.item_car,
                    parent,
                    false
                )

                val imgListCar = view.findViewById<ImageView>(R.id.imgListCar)
                val tvListCarName = view.findViewById<TextView>(R.id.tvListCarName)
                val tvListCarDetails = view.findViewById<TextView>(R.id.tvListCarDetails)

                val car = availableCars[position]

                imgListCar.setImageResource(car.image)
                tvListCarName.text = "${car.name} ${car.model}"
                tvListCarDetails.text =
                    "Year: ${car.year}\n" +
                            "Rating: ${car.rating}\n" +
                            "Kilometres: ${car.kilometres} km\n" +
                            "Daily Cost: ${car.dailyCost} Credits"

                return view
            }
        }

        lvAvailableCars.adapter = adapter

        lvAvailableCars.setOnItemClickListener { _, _, position, _ ->

            val car = availableCars[position]

            val intent = Intent(this, RentalActivity::class.java)
            intent.putExtra("car", car)
            intent.putExtra("darkMode", isDarkMode)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
