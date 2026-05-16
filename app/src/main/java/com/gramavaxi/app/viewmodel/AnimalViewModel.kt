package com.gramavaxi.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gramavaxi.app.data.AnimalEntity
import com.gramavaxi.app.repository.AnimalRepository
import kotlinx.coroutines.launch

class AnimalViewModel(private val repository: AnimalRepository) : ViewModel() {

    val allAnimals: LiveData<List<AnimalEntity>> = repository.allAnimals

    fun insert(animal: AnimalEntity) = viewModelScope.launch {
        repository.insert(animal)
    }

    fun delete(animal: AnimalEntity) = viewModelScope.launch {
        repository.delete(animal)
    }

    fun getUpcomingVaccinations(startDate: Long, endDate: Long): LiveData<List<AnimalEntity>> {
        return repository.getUpcomingVaccinations(startDate, endDate)
    }
}

class AnimalViewModelFactory(private val repository: AnimalRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnimalViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AnimalViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
