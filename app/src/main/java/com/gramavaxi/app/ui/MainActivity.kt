package com.gramavaxi.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.gramavaxi.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.title = "Grama-Vaxi Home"

        binding.btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterAnimalActivity::class.java))
        }

        binding.btnRecords.setOnClickListener {
            startActivity(Intent(this, AnimalRecordsActivity::class.java))
        }

        binding.btnCalendar.setOnClickListener {
            startActivity(Intent(this, VaccineCalendarActivity::class.java))
        }

        binding.btnDisease.setOnClickListener {
            startActivity(Intent(this, DiseaseReportActivity::class.java))
        }
    }
}
