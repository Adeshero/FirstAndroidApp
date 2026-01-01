package com.example.myandroidapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        val receivedEmail = intent.getStringExtra("email_key")
        val  tvEmail = findViewById<TextView>(R.id.tvEmailDisplay)
        tvEmail.text ="Logged in as : $receivedEmail"

        findViewById<Button>(R.id.btnOpenWebsite).setOnClickListener {

            val urlIntent= Intent(Intent.ACTION_VIEW)
            urlIntent.data = Uri.parse("https://www.google.com")

            // Prevent crash if no browser available
            if (urlIntent.resolveActivity(packageManager) != null){
                startActivity(urlIntent)
            }
        }
        // Dialer button
        findViewById<Button>(R.id.btnCallNumber).setOnClickListener {
            val dialIntent = Intent(Intent.ACTION_DIAL)
            dialIntent.data = Uri.parse("tel:123456789")

            if (dialIntent.resolveActivity(packageManager) != null){
                startActivity(dialIntent)

            }
        }

        // Email button
        findViewById<Button>(R.id.btnSendEmail).setOnClickListener {

            val emailIntent = Intent(Intent.ACTION_SENDTO)
            emailIntent.data = Uri.parse("mailto:cybermastering2002@gmail.com")
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Hello from the app")

            if (emailIntent.resolveActivity(packageManager) != null){
                startActivity(Intent.createChooser(emailIntent,"Send Email"))
            }
        }

        // Map button
        findViewById<Button>(R.id.btnOpenMap).setOnClickListener {
            val mapIntent = Intent(Intent.ACTION_VIEW)
            mapIntent.data = Uri.parse("geo:37.7749,-122.4194")

            if (mapIntent.resolveActivity(packageManager) != null){
                startActivity(mapIntent)
            }
        }

        findViewById<Button>(R.id.btnOpenProfile).setOnClickListener {
            val intent = Intent("com.MyAndroidApp.OPEN_PROFILE")

            // safety check
            if (intent.resolveActivity(packageManager) != null){
                startActivity(intent)

            }else{
                Toast.makeText(this, "No Activity can handle this action", Toast.LENGTH_SHORT).show()

            }
        }


    }
}