package com.gramavaxi.app.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.gramavaxi.app.GramaVaxiApp
import com.gramavaxi.app.adapter.AnimalAdapter
import com.gramavaxi.app.databinding.ActivityAnimalRecordsBinding
import com.gramavaxi.app.viewmodel.AnimalViewModel
import com.gramavaxi.app.viewmodel.AnimalViewModelFactory

class AnimalRecordsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAnimalRecordsBinding
    private val animalViewModel: AnimalViewModel by viewModels {
        AnimalViewModelFactory((application as GramaVaxiApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnimalRecordsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Animal Records"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val adapter = AnimalAdapter { animal ->
            animalViewModel.delete(animal)
        }

        binding.rvAnimals.adapter = adapter
        binding.rvAnimals.layoutManager = LinearLayoutManager(this)

        animalViewModel.allAnimals.observe(this) { animals ->
            animals?.let {
                adapter.setAnimals(it)
                if (it.isEmpty()) {
                    binding.tvEmpty.visibility = View.VISIBLE
                } else {
                    binding.tvEmpty.visibility = View.GONE
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
