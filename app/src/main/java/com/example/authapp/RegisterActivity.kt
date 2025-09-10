package com.example.authapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    companion object {
        const val EXTRA_USERNAME = "extra_username"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_PHONE = "extra_phone"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            btnRegister.setOnClickListener {
                // Ambil data dari EditText
                val username = etUsername.text.toString()
                val email = etEmail.text.toString()
                val phone = etPhone.text.toString()

                // Intent ke HomepageActivity
                val intentToHomepage = Intent(this@RegisterActivity, HomepageActivity::class.java)
                intentToHomepage.putExtra(EXTRA_USERNAME, username)
                intentToHomepage.putExtra(EXTRA_EMAIL, email)
                intentToHomepage.putExtra(EXTRA_PHONE, phone)

                startActivity(intentToHomepage)
                finish() // Supaya RegisterActivity tidak bisa kembali dengan tombol back
            }

            tvLoginLink.setOnClickListener {
                val intentToLogin = Intent(this@RegisterActivity, LoginActivity::class.java)
                startActivity(intentToLogin)
            }

            tvLoginLink.setOnTouchListener { view, event ->
                when (event.action) {
                    android.view.MotionEvent.ACTION_DOWN -> {
                        tvLoginLink.paintFlags =
                            tvLoginLink.paintFlags or android.graphics.Paint.UNDERLINE_TEXT_FLAG
                        tvLoginLink.alpha = 0.7f
                    }
                    android.view.MotionEvent.ACTION_UP,
                    android.view.MotionEvent.ACTION_CANCEL -> {
                        tvLoginLink.paintFlags =
                            tvLoginLink.paintFlags and android.graphics.Paint.UNDERLINE_TEXT_FLAG.inv()
                        tvLoginLink.alpha = 1.0f
                    }
                }
                false
            }
        }
    }
}
