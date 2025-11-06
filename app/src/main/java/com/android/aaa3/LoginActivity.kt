package com.android.aaa3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin: Button = findViewById(R.id.btn_login)
        val etEmail: EditText = findViewById(R.id.et_email)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            // *** SIMPLIFIED MOCK LOGIN LOGIC ***
            if (email.isNotEmpty()) {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()
                // Navigate to ProductListActivity
                startActivity(Intent(this, ProductListActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Please enter email/password", Toast.LENGTH_SHORT).show()
            }
        }
    }
}