package com.example.logging

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import timber.log.Timber

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Timber.plant(Timber.DebugTree())

        val editText: EditText = findViewById(R.id.edit_text_message)
        val logButton: Button = findViewById(R.id.button_log)
        val timberButton: Button = findViewById(R.id.button_timber)

        logButton.setOnClickListener {
            Log.v("From EditText", editText.text.toString())
        }

        timberButton.setOnClickListener {
            Timber.v(editText.text.toString())
        }
    }
}
