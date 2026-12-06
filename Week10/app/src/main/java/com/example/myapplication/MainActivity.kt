
package com.example.myapplication

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), SensorEventListener {

    lateinit var mSensorManager: SensorManager
    var mSensors: Sensor? = null
    lateinit var txtSensorvalues: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.template_layout)

        mSensorManager = getSystemService(Context.SENSOR_SERVICE)
                as SensorManager

        mSensors = mSensorManager.getDefaultSensor(
            Sensor.TYPE_RELATIVE_HUMIDITY
        )

        txtSensorvalues = findViewById(R.id.txtSensorvalues)

        if (mSensors == null) {
            txtSensorvalues.text = "Humidity sensor not available"
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {

        if (event != null &&
            event.sensor.type == Sensor.TYPE_RELATIVE_HUMIDITY) {

            val humidity = event.values[0]

            txtSensorvalues.text = humidity.toString() + " %"
        }
    }

    override fun onAccuracyChanged(
        sensor: Sensor?,
        accuracy: Int
    ) {

    }

    override fun onResume() {
        super.onResume()

        mSensors?.let {
            mSensorManager.registerListener(
                this,
                it,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
    }

    override fun onPause() {
        super.onPause()

        mSensorManager.unregisterListener(this)
    }
}
