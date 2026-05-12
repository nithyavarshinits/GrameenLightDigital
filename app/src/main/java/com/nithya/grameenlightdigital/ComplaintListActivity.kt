package com.nithya.grameenlightdigital

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class ComplaintListActivity : AppCompatActivity() {
    private val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_complaint_list)

        val listView = findViewById<ListView>(R.id.listViewComplaints)

        db.collection("complaints").get()
            .addOnSuccessListener { result ->
                val items = result.documents.map { doc ->
                    "🔦 Pole: ${doc.getString("poleId")}\n" +
                            "Status: ${doc.getString("status")}\n" +
                            "Complaint ID: ${doc.getString("complaintId")}\n" +
                            "Progress: ${doc.getString("complaintStatus")}"
                }
                if (items.isEmpty()) {
                    listView.adapter = ArrayAdapter(
                        this,
                        android.R.layout.simple_list_item_1,
                        listOf("No complaints yet!")
                    )
                } else {
                    listView.adapter = ArrayAdapter(
                        this,
                        android.R.layout.simple_list_item_1,
                        items
                    )
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load complaints", Toast.LENGTH_SHORT).show()
            }
    }
}