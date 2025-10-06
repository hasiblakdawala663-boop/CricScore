package com.example.cricscore

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class registration : AppCompatActivity() {

    private lateinit var playerName: EditText
    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var playerRole: Spinner
    private lateinit var playerType: Spinner
    private lateinit var registerButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registration)
            val roleSpinner = findViewById<Spinner>(R.id.playerRole)
            val typeSpinner = findViewById<Spinner>(R.id.playerType)
            val registerButton = findViewById<Button>(R.id.registerButton)

    }
}