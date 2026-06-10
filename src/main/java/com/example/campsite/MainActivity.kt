package com.example.campsite

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Parallel arrays
    companion object {
        val items = mutableListOf("Tent", "Torch")
        val categories = mutableListOf("Shelter", "Safety")
        val quantities = mutableListOf(3, 2)
        val comments = mutableListOf("Waterproof", "Check batteries")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnAddGear: Button = findViewById(R.id.btnAddGear)
        val btnViewDetails: Button = findViewById(R.id.btnViewDetails)

        btnAddGear.setOnClickListener {
            startActivity(Intent(this, AddGearActivity::class.java))
        }

        btnViewDetails.setOnClickListener {
            startActivity(Intent(this, DetailActivity::class.java))
        }
    }
}
