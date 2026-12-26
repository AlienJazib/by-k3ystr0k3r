package com.alienjazib.sensorinventory

import android.app.Activity
import android.graphics.Typeface
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        val sensors = sensorManager.getSensorList(Sensor.TYPE_ALL).sortedBy { it.name.lowercase() }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(20))
        }

        content.addView(heading("Sensor inventory", 28f))
        content.addView(TextView(this).apply {
            text = "Lists every sensor exposed by Android on this device. Hardware sensors not exposed by the OS cannot be detected."
            textSize = 16f
            setPadding(0, dp(8), 0, dp(20))
        })
        content.addView(heading("${sensors.size} sensor${if (sensors.size == 1) "" else "s"}", 20f))

        if (sensors.isEmpty()) {
            content.addView(TextView(this).apply {
                text = "Android reported no sensors on this device."
                textSize = 16f
                setPadding(0, dp(12), 0, 0)
            })
        } else {
            val list = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
            }
            sensors.forEach { sensor ->
                list.addView(sensorDetails(sensor))
                list.addView(View(this).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dp(1)
                    )
                    setBackgroundColor(0xffdddddd.toInt())
                })
            }
            val scroll = ScrollView(this)
            scroll.addView(list)
            content.addView(
                scroll,
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
            )
        }

        setContentView(content)
    }

    private fun heading(text: String, size: Float): TextView = TextView(this).apply {
        this.text = text
        textSize = size
        setTypeface(typeface, Typeface.BOLD)
    }

    private fun sensorDetails(sensor: Sensor): TextView = TextView(this).apply {
        text = buildString {
            append(sensor.name)
            append("\nType: ").append(sensorTypeName(sensor.type))
            append("\nVendor: ").append(sensor.vendor)
            append("\nVersion: ").append(sensor.version)
            append("\nMaximum range: ").append(sensor.maximumRange)
            append("\nResolution: ").append(sensor.resolution)
            append("\nPower: ").append(sensor.power).append(" mA")
            append("\nMinimum delay: ").append(sensor.minDelay).append(" us")
            append("\nMaximum delay: ").append(sensor.maxDelay).append(" us")
            append("\nWake-up sensor: ").append(if (sensor.isWakeUpSensor) "yes" else "no")
            append("\nString type: ").append(sensor.stringType)
        }
        textSize = 16f
        setPadding(0, dp(12), 0, dp(12))
    }

    private fun sensorTypeName(type: Int): String = when (type) {
        Sensor.TYPE_ACCELEROMETER -> "Accelerometer"
        Sensor.TYPE_MAGNETIC_FIELD -> "Magnetometer"
        Sensor.TYPE_GYROSCOPE -> "Gyroscope"
        Sensor.TYPE_LIGHT -> "Light"
        Sensor.TYPE_PRESSURE -> "Pressure / barometer"
        Sensor.TYPE_PROXIMITY -> "Proximity"
        Sensor.TYPE_GRAVITY -> "Gravity"
        Sensor.TYPE_LINEAR_ACCELERATION -> "Linear acceleration"
        Sensor.TYPE_ROTATION_VECTOR -> "Rotation vector"
        Sensor.TYPE_RELATIVE_HUMIDITY -> "Relative humidity"
        Sensor.TYPE_AMBIENT_TEMPERATURE -> "Ambient temperature"
        Sensor.TYPE_GAME_ROTATION_VECTOR -> "Game rotation vector"
        Sensor.TYPE_SIGNIFICANT_MOTION -> "Significant motion"
        Sensor.TYPE_STEP_DETECTOR -> "Step detector"
        Sensor.TYPE_STEP_COUNTER -> "Step counter"
        Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR -> "Geomagnetic rotation vector"
        Sensor.TYPE_HEART_RATE -> "Heart rate"
        Sensor.TYPE_POSE_6DOF -> "Pose 6DoF"
        else -> "Type $type"
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
