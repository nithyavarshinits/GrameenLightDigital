package com.nithya.grameenlightdigital

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class PoleListActivity : AppCompatActivity() {
    private val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pole_list)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewPoles)
        recyclerView.layoutManager = GridLayoutManager(this, 3)

        db.collection("poles").get()
            .addOnSuccessListener { result ->
                val poles = result.toObjects(Pole::class.java)
                recyclerView.adapter = PoleAdapter(poles) { pole ->
                    val intent = Intent(this, ReportActivity::class.java)
                    intent.putExtra("poleId", pole.poleId)
                    startActivity(intent)
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load poles", Toast.LENGTH_SHORT).show()
            }
    }
}