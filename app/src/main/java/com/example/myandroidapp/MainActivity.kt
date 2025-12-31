package com.example.myandroidapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val email=findViewById<EditText>(R.id.etEmail)
        val password=findViewById<EditText>(R.id.etPassword)
        val btnLogin=findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener {

            val emailText = email.text.toString().trim()
            if (emailText.isEmpty()){
                Toast.makeText(this, "Enter your email ", Toast.LENGTH_SHORT).show()

            }else{
                Intent(this, HomeActivity::class.java).apply {
                    putExtra("email_key",emailText)
                    startActivity(this)
                }
            }
        }

        val btnSettings = findViewById<Button>(R.id.btnOpenSettings)

        btnSettings.setOnClickListener {
            val intent = Intent(this, settingActivity::class.java)
            startActivity(intent)
        }


    }
}