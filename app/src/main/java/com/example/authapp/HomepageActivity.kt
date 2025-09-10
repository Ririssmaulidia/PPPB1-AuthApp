package com.example.authapp

import android.app.Activity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.databinding.ActivityHomepageBinding

class HomepageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomepageBinding

//    companion object {
//        const val EXTRA_USERNAME = "extra_username"
//    }

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()){
            result -> if (result.resultCode == Activity.RESULT_OK){
        val data = result.data

        val username = data?.getStringExtra(RegisterActivity.EXTRA_USERNAME)
        val email = data?.getStringExtra(RegisterActivity.EXTRA_EMAIL)
        val phone = data?.getStringExtra(RegisterActivity.EXTRA_PHONE)

        "$username".also { binding.tvUsername.text = it }
        binding.tvEmail.text = "$email"
        binding.tvPhone.text = "$phone"
    }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding  = ActivityHomepageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val username = intent.getStringExtra(RegisterActivity.EXTRA_USERNAME)
        val email = intent.getStringExtra(RegisterActivity.EXTRA_EMAIL)
        val phone = intent.getStringExtra(RegisterActivity.EXTRA_PHONE)

        with(binding){
            tvUsername.text = username
            tvEmail.text = email
            tvPhone.text = phone
        }

    }
}