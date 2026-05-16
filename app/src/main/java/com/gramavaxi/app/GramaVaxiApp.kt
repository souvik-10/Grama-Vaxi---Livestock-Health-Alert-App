package com.gramavaxi.app

import android.app.Application
import com.gramavaxi.app.data.AppDatabase
import com.gramavaxi.app.repository.AnimalRepository

class GramaVaxiApp : Application() {
    // Lazy load the database and repository
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { AnimalRepository(database.animalDao()) }
}
