package com.satya.praktikum3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.satya.praktikum3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.inputFullName.text.toString()
            val username = binding.inputUsername.text.toString()
            val ageText = binding.inputAge.text.toString()
            val email = binding.inputEmail.text.toString()
            val password = binding.inputPassword.text.toString()
            val confirmPassword = binding.inputConfirmPassword.text.toString()

            val gender = if (binding.radioMale.isChecked) "Laki-laki" else "Perempuan"

            if (fullName.isEmpty() || username.isEmpty() || ageText.isEmpty() ||
                email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()
            ) {
                Toast.makeText(this, "Semuanya harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!email.contains("@")) {
                Toast.makeText(this, "Email harus mengandung '@'", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val age = try {
                ageText.toInt()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Umur harus angka ya!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Konfirmasi Password harus sama kayak Password!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("FULL_NAME", fullName)
                putExtra("USERNAME", username)
                putExtra("AGE", age.toString())
                putExtra("EMAIL", email)
                putExtra("GENDER", gender)
            }
            startActivity(intent)
        }
    }
}