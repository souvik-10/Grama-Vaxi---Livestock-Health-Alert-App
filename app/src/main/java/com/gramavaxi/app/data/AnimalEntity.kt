package com.gramavaxi.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animals")
data class AnimalEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val type: String, // Sheep, Goat, Cattle
    val breed: String,
    val ageMonths: Int,
    val gender: String,
    val ownerName: String,
    val villageName: String,
    val lastVaccineDate: Long, // timestamp
    val nextVaccineDate: Long, // timestamp
    val photoUri: String? = null
)
