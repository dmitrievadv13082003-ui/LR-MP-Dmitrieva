package com.example.components

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val okButton = findViewById<Button>(R.id.okButton)

        okButton.setOnClickListener {
            val text = nameEditText.text.toString().trim()
            val message = if (text.isNotEmpty()) text else getString(R.string.ok_toast)
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }
}
