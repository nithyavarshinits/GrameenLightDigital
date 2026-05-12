package com.nithya.grameenlightdigital

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class MainActivity : AppCompatActivity() {
    private val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvEnergy = findViewById<TextView>(R.id.tvEnergyCounter)
        val tvThemeLabel = findViewById<TextView>(R.id.tvThemeLabel)
        val switchTheme = findViewById<Switch>(R.id.switchTheme)

        // Energy counter
        db.collection("complaints").get()
            .addOnSuccessListener { result ->
                val daytimeCount = result.documents.count {
                    it.getString("status") == "ON in Daytime"
                }
                tvEnergy.text = "⚡ $daytimeCount lights reported ON in daytime this month — Energy being saved!"
            }
            .addOnFailureListener {
                tvEnergy.text = "⚡ Energy data unavailable"
            }

        // Theme toggle
        switchTheme.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                tvThemeLabel.text = "🌙 Night Audit Mode"
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                tvThemeLabel.text = "☀️ Day Audit Mode"
            }
        }

        findViewById<Button>(R.id.btnViewPoles).setOnClickListener {
            startActivity(Intent(this, PoleListActivity::class.java))
        }

        findViewById<Button>(R.id.btnViewComplaints).setOnClickListener {
            startActivity(Intent(this, ComplaintListActivity::class.java))
        }
    }
}