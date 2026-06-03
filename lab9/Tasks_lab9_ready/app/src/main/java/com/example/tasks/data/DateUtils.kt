package com.example.tasks.data

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object DateUtils {
    private val dateFormat = SimpleDateFormat("d MMMM yyyy", Locale("ru"))
    private val shortDateFormat = SimpleDateFormat("dd.MM.yyyy", Locale("ru"))

    fun todayMillis(): Long = normalizeDate(System.currentTimeMillis())

    fun normalizeDate(millis: Long): Long {
        return Calendar.getInstance().apply {
            timeInMillis = millis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    fun addDays(millis: Long, days: Int): Long {
        return Calendar.getInstance().apply {
            timeInMillis = normalizeDate(millis)
            add(Calendar.DAY_OF_YEAR, days)
        }.timeInMillis
    }

    fun fullDate(millis: Long): String = dateFormat.format(normalizeDate(millis))

    fun shortDate(millis: Long): String = shortDateFormat.format(normalizeDate(millis))

    fun formatTime(hour: Int, minute: Int): String = "%02d:%02d".format(hour, minute)

    fun formatDateTime(dateMillis: Long, hour: Int, minute: Int): String {
        return "${shortDate(dateMillis)} ${formatTime(hour, minute)}"
    }
}
