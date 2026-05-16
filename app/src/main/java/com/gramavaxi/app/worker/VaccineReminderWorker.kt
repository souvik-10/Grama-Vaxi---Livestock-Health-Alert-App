package com.gramavaxi.app.worker

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.gramavaxi.app.utils.NotificationHelper

class VaccineReminderWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
        val animalName = inputData.getString("animal_name") ?: "Your Animal"
        val villageName = inputData.getString("village_name") ?: "Your Village"
        
        // Simulating the doctor's arrival alert
        val message = "Doctor arriving at $villageName tomorrow! $animalName's vaccination is due."
        
        NotificationHelper.sendNotification(applicationContext, "Vaccine Camp Alert", message)
        
        return Result.success()
    }
}
