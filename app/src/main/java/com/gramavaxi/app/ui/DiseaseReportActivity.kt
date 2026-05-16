package com.gramavaxi.app.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.gramavaxi.app.GramaVaxiApp
import com.gramavaxi.app.databinding.ActivityDiseaseReportBinding
import com.gramavaxi.app.viewmodel.AnimalViewModel
import com.gramavaxi.app.viewmodel.AnimalViewModelFactory

class DiseaseReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDiseaseReportBinding
    private val animalViewModel: AnimalViewModel by viewModels {
        AnimalViewModelFactory((application as GramaVaxiApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDiseaseReportBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Disease Report"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        animalViewModel.allAnimals.observe(this) { animals ->
            val animalNames = animals.map { "${it.name} (${it.type})" }
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, animalNames)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerAnimals.adapter = adapter
        }

        binding.btnSubmit.setOnClickListener {
            if (binding.etSymptoms.text.toString().isNotEmpty()) {
                // Simulate backend submission
                Toast.makeText(this, "Local Vet has been notified successfully", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "Please enter symptoms", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
