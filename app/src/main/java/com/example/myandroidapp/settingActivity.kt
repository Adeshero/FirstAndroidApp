package com.example.myandroidapp

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class settingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_setting)


        val rowNotifications = findViewById<LinearLayout>(R.id.rowNotifications)
        val rowDarkMode = findViewById<LinearLayout>(R.id.rowDarkMode)
        val rowLanguage = findViewById<LinearLayout>(R.id.rowLanguage)
        val rowPrivacy = findViewById<LinearLayout>(R.id.rowPrivacyPolicy)

        // set text
        rowNotifications.findViewById<TextView>(R.id.tvSettingTitle).text = "Enable Notifications"
        rowDarkMode.findViewById<TextView>(R.id.tvSettingTitle).text = "Dark Mode"
        rowLanguage.findViewById<TextView>(R.id.tvSettingTitle).text = "Language"
        rowPrivacy.findViewById<TextView>(R.id.tvSettingTitle).text = "privacy Policy "
    }
}

