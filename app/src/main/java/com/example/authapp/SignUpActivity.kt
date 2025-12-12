package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.data.UserRepository
import com.example.authapp.models.User
import com.example.authapp.utils.Validator

class SignUpActivity : AppCompatActivity() {

    private var passwordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnToggle = findViewById<ImageButton>(R.id.btnTogglePassword)
        val chkTerms = findViewById<CheckBox>(R.id.chkTerms)
        val btnCreate = findViewById<Button>(R.id.btnCreateAccount)
        val txtSignIn = findViewById<TextView>(R.id.txtSignIn)

        btnToggle.setOnClickListener {
            passwordVisible = !passwordVisible
            if (passwordVisible) {
                edtPassword.transformationMethod = null
                btnToggle.setImageResource(R.drawable.ic_eye_open)
            } else {
                edtPassword.transformationMethod = PasswordTransformationMethod()
                btnToggle.setImageResource(R.drawable.ic_eye_closed)
            }
            edtPassword.setSelection(edtPassword.text.length)
        }

        txtSignIn.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
        }

        btnCreate.setOnClickListener {
            val name = edtName.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val pass = edtPassword.text.toString()

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "All fields required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!Validator.isValidEmail(email)) {
                Toast.makeText(this, "Invalid email!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!Validator.isValidPassword(pass)) {
                Toast.makeText(this, "Password too short!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!chkTerms.isChecked) {
                Toast.makeText(this, "Please accept Terms!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = User(name, email, pass)
            UserRepository.addUser(user)

            Toast.makeText(this, "Account Created!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, SignInActivity::class.java))
        }
    }
}
