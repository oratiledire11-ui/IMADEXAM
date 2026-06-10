package com.example.campsite

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class AddGearActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_gear)

        val itemInput: EditText = findViewById(R.id.itemInput)
        val categoryInput: EditText = findViewById(R.id.categoryInput)
        val quantityInput: EditText = findViewById(R.id.quantityInput)
        val commentInput: EditText = findViewById(R.id.commentInput)
        val btnSave: Button = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            val item = itemInput.text.toString()
            val category = categoryInput.text.toString()
            val quantity = quantityInput.text.toString().toIntOrNull() ?: 0
            val comment = commentInput.text.toString()

            MainActivity.items.add(item)
            MainActivity.categories.add(category)
            MainActivity.quantities.add(quantity)
            MainActivity.comments.add(comment)

            finish() // Return to Main Screen
        }
    }
}
