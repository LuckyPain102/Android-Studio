
package com.example.week9

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.system.measureTimeMillis

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        callThread()
    }

    fun callThread() {
        lifecycleScope.launch(Dispatchers.IO) {

            val executeTime = measureTimeMillis {

                // Start Thread 1 asynchronously
                val job1 = async {
                    Thread1()
                }

                // Start Thread 2 asynchronously
                val job2 = async {
                    Thread2()
                }

                // Wait for both results
                val result1 = job1.await()
                val result2 = job2.await()

                // Combine results
                val result = result1 + result2

                Log.d("T1", "Result: " + result)
            }

            Log.d("T1", "Execute time: " + executeTime.toString())
        }
    }

    // Thread 1
    suspend fun Thread1(): String {
        Log.d("T1", "Start Thread 1")

        delay(1700)

        Log.d("T1", "Finish Thread 1")

        return "Thread 1"
    }

    // Thread 2
    suspend fun Thread2(): String {
        Log.d("T1", "Start Thread 2")

        delay(1000)

        Log.d("T1", "Finish Thread 2")

        return "Thread 2"
    }
}
