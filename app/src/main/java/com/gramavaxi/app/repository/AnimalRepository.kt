package com.gramavaxi.app.repository

import androidx.lifecycle.LiveData
import com.gramavaxi.app.data.AnimalDao
import com.gramavaxi.app.data.AnimalEntity

class AnimalRepository(private val animalDao: AnimalDao) {

    val allAnimals: LiveData<List<AnimalEntity>> = animalDao.getAllAnimals()

    suspend fun insert(animal: AnimalEntity) {
        animalDao.insert(animal)
    }

    suspend fun delete(animal: AnimalEntity) {
        animalDao.delete(animal)
    }

    fun getUpcomingVaccinations(startDate: Long, endDate: Long): LiveData<List<AnimalEntity>> {
        return animalDao.getUpcomingVaccinations(startDate, endDate)
    }
}
