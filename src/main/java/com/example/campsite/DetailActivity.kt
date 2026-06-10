package com.example.campsite

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        
        val textView: TextView = findViewById(R.id.textViewDetails)
        val details = StringBuilder()

        for (i in MainActivity.items.indices) {
            details.append("${MainActivity.items[i]} - ")
                .append("${MainActivity.categories[i]} - ")
                .append("Qty: ${MainActivity.quantities[i]} - ")
                .append("Note: ${MainActivity.comments[i]}\n\n")
        }

        textView.text = details.toString()
    }
}
