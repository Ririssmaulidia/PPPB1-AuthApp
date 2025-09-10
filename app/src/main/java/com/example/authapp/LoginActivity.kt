package com.example.authapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.RegisterActivity.Companion.EXTRA_USERNAME
import com.example.authapp.databinding.ActivityHomepageBinding
import com.example.authapp.databinding.ActivityLoginBinding
import com.example.authapp.databinding.ActivityRegisterBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding){

            btnLogin.setOnClickListener {
                val intentToMainActivity = Intent(this@LoginActivity, HomepageActivity::class.java)

                intentToMainActivity.putExtra(EXTRA_USERNAME,
                    etUsername.text.toString())

                startActivity(intentToMainActivity)
            }

            tvRegisterLink.setOnClickListener {
                val  intentToRegister = Intent(this@LoginActivity, RegisterActivity::class.java)
                startActivity(intentToRegister)
            }
        }

    }
}