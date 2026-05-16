package com.gramavaxi.app.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface AnimalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(animal: AnimalEntity)

    @Update
    suspend fun update(animal: AnimalEntity)

    @Delete
    suspend fun delete(animal: AnimalEntity)

    @Query("SELECT * FROM animals ORDER BY id DESC")
    fun getAllAnimals(): LiveData<List<AnimalEntity>>

    @Query("SELECT * FROM animals WHERE nextVaccineDate BETWEEN :startDate AND :endDate ORDER BY nextVaccineDate ASC")
    fun getUpcomingVaccinations(startDate: Long, endDate: Long): LiveData<List<AnimalEntity>>
}
