package com.example.week8

import android.os.Bundle
import android.content.Context
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnRead = findViewById<Button>(R.id.btnRead)
        val txtInfor = findViewById<TextView>(R.id.txtInfor)

        btnSave.setOnClickListener {

            val file = openFileOutput(
                "test.txt",
                Context.MODE_PRIVATE
            )

            val message = "Hello world\n"

            file.write(message.toByteArray())

            file.close()

            Toast.makeText(
                this,
                "File saved!",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnRead.setOnClickListener {

            var file = openFileInput("test.txt")

            val data = ByteArray(1024)

            file.read(data)

            txtInfor.text = data.toString(Charsets.UTF_8)

            file.close()
        }
    }
}