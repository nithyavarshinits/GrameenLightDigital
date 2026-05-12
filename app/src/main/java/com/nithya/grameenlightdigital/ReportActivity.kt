package com.nithya.grameenlightdigital

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class ReportActivity : AppCompatActivity() {
    private val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        val poleId = intent.getStringExtra("poleId") ?: ""
        val tvPoleId = findViewById<TextView>(R.id.tvPoleId)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupStatus)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        tvPoleId.text = "Pole ID: $poleId"

        btnSubmit.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a status", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val status = findViewById<RadioButton>(selectedId).text.toString()
            val complaintId = "CMP-${System.currentTimeMillis()}"

            // Save complaint
            val report = hashMapOf(
                "poleId" to poleId,
                "status" to status,
                "complaintId" to complaintId,
                "complaintStatus" to "Pending"
            )

            db.collection("complaints").add(report)
                .addOnSuccessListener {
                    // Also update the pole status so color changes!
                    db.collection("poles")
                        .whereEqualTo("poleId", poleId)
                        .get()
                        .addOnSuccessListener { result ->
                            for (doc in result.documents) {
                                db.collection("poles")
                                    .document(doc.id)
                                    .update("status", status)
                            }
                        }
                    Toast.makeText(
                        this,
                        "✅ Complaint $complaintId submitted!",
                        Toast.LENGTH_LONG
                    ).show()
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed to submit", Toast.LENGTH_SHORT).show()
                }
        }
    }
}