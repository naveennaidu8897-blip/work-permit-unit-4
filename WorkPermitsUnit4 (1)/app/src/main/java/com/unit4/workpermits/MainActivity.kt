package com.unit4.workpermits

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.unit4.workpermits.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnNewPermit.setOnClickListener {
            // Future: open permit form
        }
    }
}
