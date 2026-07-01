package com.example.seemypresenceapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class DashboardActivity : AppCompatActivity() {

    private lateinit var tvDate: TextView
    private val handler = Handler(Looper.getMainLooper())
    private val timeRunnable = object : Runnable {
        override fun run() {
            updateDateTime()
            handler.postDelayed(this, 1000) // Update every second
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvDate = findViewById(R.id.tvDate)
        
        // Start live clock
        handler.post(timeRunnable)
    }

    private fun updateDateTime() {
        val sdf = SimpleDateFormat("EEEE, MMMM dd | hh:mm:ss a", Locale.getDefault())
        val currentDateAndTime: String = sdf.format(Date())
        tvDate.text = currentDateAndTime
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(timeRunnable) // Stop updates when activity is destroyed
    }
}
