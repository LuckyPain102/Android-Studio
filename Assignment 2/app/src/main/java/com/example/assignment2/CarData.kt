package com.example.assignment2

data class RentalRecord(
    val car: Car,
    val totalCost: Int
)

object CarData {

    var balance = 500

    val cars = mutableListOf(
        Car("Toyota", "Camry", 2023, 4.5f, 15000, 50, R.drawable.toyota),
        Car("Honda", "Civic", 2022, 4.0f, 20000, 45, R.drawable.honda),
        Car("BMW", "320i", 2024, 5.0f, 8000, 55, R.drawable.bmw),
        Car("Mazda", "CX-5", 2023, 4.5f, 12000, 40, R.drawable.mazda),
        Car("Mercedes", "C200", 2021, 4.0f, 30000, 52, R.drawable.merc)
    )

    val rentedCars = mutableListOf<RentalRecord>()
    val favouriteCars = mutableListOf<Car>()
}