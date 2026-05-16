package com.gramavaxi.app.utils

object Constants {
    const val VACCINE_REMINDER_WORK_NAME = "VaccineReminderWork"
    const val NOTIFICATION_CHANNEL_ID = "vaccine_alert_channel"
    const val NOTIFICATION_CHANNEL_NAME = "Vaccine Alerts"
    
    // Default 6 months for next vaccine date (approx 180 days)
    const val VACCINE_INTERVAL_DAYS = 180L 
    const val DAYS_IN_MS = 24 * 60 * 60 * 1000L
}
