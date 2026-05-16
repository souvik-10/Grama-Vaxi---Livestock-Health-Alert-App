package com.gramavaxi.app.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.gramavaxi.app.GramaVaxiApp
import com.gramavaxi.app.adapter.AnimalAdapter
import com.gramavaxi.app.databinding.ActivityVaccineCalendarBinding
import com.gramavaxi.app.utils.Constants
import com.gramavaxi.app.viewmodel.AnimalViewModel
import com.gramavaxi.app.viewmodel.AnimalViewModelFactory

class VaccineCalendarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVaccineCalendarBinding
    private val animalViewModel: AnimalViewModel by viewModels {
        AnimalViewModelFactory((application as GramaVaxiApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVaccineCalendarBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Vaccine Calendar"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val adapter = AnimalAdapter { animal ->
            animalViewModel.delete(animal)
        }

        binding.rvCalendar.adapter = adapter
        binding.rvCalendar.layoutManager = LinearLayoutManager(this)

        val now = System.currentTimeMillis()
        val nextMonth = now + (30 * Constants.DAYS_IN_MS)

        animalViewModel.getUpcomingVaccinations(now, nextMonth).observe(this) { animals ->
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
