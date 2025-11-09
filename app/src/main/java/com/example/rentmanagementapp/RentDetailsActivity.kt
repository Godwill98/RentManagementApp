package com.example.rentmanagementapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RentDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rent_details)

        val tvTenantName = findViewById<TextView>(R.id.tvTenantName)
        val tvRentAmount = findViewById<TextView>(R.id.tvRentAmount)

        // Retrieve data from the Intent that started this Activity
        val tenantName = intent.getStringExtra("TENANT_NAME") // returns nullable String?
        val rentAmount = intent.getDoubleExtra("RENT_AMOUNT", 0.0) // returns double or default

        // Show the data (handle nullable safely)
        tvTenantName.text = "Tenant Name: ${tenantName ?: "Unknown"}"
        tvRentAmount.text = "Rent Amount: ${String.format("%.2f", rentAmount)}"
    }
}
