package com.example.authapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.data.UserRepository

class SignInActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            val pass = edtPassword.text.toString()

            val success = UserRepository.login(email, pass)

            if (success)
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
            else
                Toast.makeText(this, "Invalid credentials!", Toast.LENGTH_SHORT).show()
        }
    }
}
