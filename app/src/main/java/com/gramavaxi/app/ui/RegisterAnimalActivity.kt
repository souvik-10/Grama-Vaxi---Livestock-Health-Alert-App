package com.gramavaxi.app.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.gramavaxi.app.GramaVaxiApp
import com.gramavaxi.app.R
import com.gramavaxi.app.databinding.ActivityRegisterAnimalBinding
import com.gramavaxi.app.data.AnimalEntity
import com.gramavaxi.app.utils.Constants
import com.gramavaxi.app.viewmodel.AnimalViewModel
import com.gramavaxi.app.viewmodel.AnimalViewModelFactory
import com.gramavaxi.app.worker.VaccineReminderWorker
import java.util.concurrent.TimeUnit

class RegisterAnimalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterAnimalBinding
    private val animalViewModel: AnimalViewModel by viewModels {
        AnimalViewModelFactory((application as GramaVaxiApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterAnimalBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Register Animal"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        ArrayAdapter.createFromResource(
            this,
            R.array.animal_types,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerType.adapter = adapter
        }

        binding.btnSave.setOnClickListener {
            saveAnimalRecord()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun saveAnimalRecord() {
        val name = binding.etName.text.toString()
        val type = binding.spinnerType.selectedItem.toString()
        val breed = binding.etBreed.text.toString()
        val ageStr = binding.etAge.text.toString()
        val ownerName = binding.etOwnerName.text.toString()
        val villageName = binding.etVillageName.text.toString()

        val gender = if (binding.rbMale.isChecked) "Male" else "Female"
        
        if (name.isEmpty() || breed.isEmpty() || ageStr.isEmpty() || ownerName.isEmpty() || villageName.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val ageMonths = ageStr.toInt()
        val lastVaccineDate = System.currentTimeMillis()
        val nextVaccineDate = lastVaccineDate + Constants.VACCINE_INTERVAL_DAYS * Constants.DAYS_IN_MS

        val animal = AnimalEntity(
            name = name,
            type = type,
            breed = breed,
            ageMonths = ageMonths,
            gender = gender,
            ownerName = ownerName,
            villageName = villageName,
            lastVaccineDate = lastVaccineDate,
            nextVaccineDate = nextVaccineDate
        )

        animalViewModel.insert(animal)
        
        scheduleVaccineReminder(animal)

        Toast.makeText(this, "Record Saved Successfully", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun scheduleVaccineReminder(animal: AnimalEntity) {
        val reminderDate = animal.nextVaccineDate - (3 * Constants.DAYS_IN_MS)
        val delay = reminderDate - System.currentTimeMillis()

        if (delay > 0) {
            val data = Data.Builder()
                .putString("animal_name", animal.name)
                .putString("village_name", animal.villageName)
                .build()

            val workRequest = OneTimeWorkRequestBuilder<VaccineReminderWorker>()
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .setInputData(data)
                .build()

            WorkManager.getInstance(this).enqueue(workRequest)
        }
    }
}
