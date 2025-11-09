package com.example.rentmanagementapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTenantName = findViewById<EditText>(R.id.etTenantName)
        val etRentAmount = findViewById<EditText>(R.id.etRentAmount)
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {
            val name = etTenantName.text.toString().trim()
            val rentText = etRentAmount.text.toString().trim()

            // Basic validation
            if (name.isEmpty()) {
                etTenantName.error = "Please enter tenant name"
                etTenantName.requestFocus()
                return@setOnClickListener
            }
            if (rentText.isEmpty()) {
                etRentAmount.error = "Please enter rent amount"
                etRentAmount.requestFocus()
                return@setOnClickListener
            }

            // Convert rent amount to a number safely
            val rentAmount = try {
                rentText.toDouble()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Enter a valid number for rent", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create an explicit Intent to open RentDetailsActivity
            val intent = Intent(this, RentDetailsActivity::class.java)

            // putExtra("KEY", value) — attach data to the Intent
            intent.putExtra("TENANT_NAME", name)
            // For numeric values you can use putExtra with a Double/Int too
            intent.putExtra("RENT_AMOUNT", rentAmount)

            // startActivity launches the new screen
            startActivity(intent)
        }
    }
}
