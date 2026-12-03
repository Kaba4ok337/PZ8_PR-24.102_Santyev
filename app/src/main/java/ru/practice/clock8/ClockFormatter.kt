package ru.practice.clock8

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

internal data class ClockReading(val time: String, val date: String)

internal class ClockFormatter {
    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.ROOT)
    private val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale.forLanguageTag("ru-RU"))

    fun read(epochMillis: Long): ClockReading {
        val zone = TimeZone.getDefault()
        timeFormat.timeZone = zone
        dateFormat.timeZone = zone
        val now = Date(epochMillis)
        return ClockReading(timeFormat.format(now), dateFormat.format(now))
    }
}
