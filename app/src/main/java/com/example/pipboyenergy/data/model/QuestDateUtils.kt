package com.example.pipboyenergy.data.model

import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Calendar-date helpers that intentionally use the device's local time zone and remain compatible
 * with API 24. ISO strings are the canonical form; legacy dd.MM.yyyy backup values are accepted.
 */
object QuestDateUtils {
    private const val ISO_PATTERN = "yyyy-MM-dd"
    private const val LEGACY_PATTERN = "dd.MM.yyyy"

    fun todayIso(nowMillis: Long = System.currentTimeMillis()): String =
        formatter(ISO_PATTERN).format(Date(nowMillis))

    fun normalize(value: String): String? {
        val trimmed = value.trim()
        if (trimmed.isEmpty()) return null
        parseExact(trimmed, ISO_PATTERN)?.let { return formatter(ISO_PATTERN).format(it) }
        parseExact(trimmed, LEGACY_PATTERN)?.let { return formatter(ISO_PATTERN).format(it) }
        return null
    }

    fun isSameDay(first: String, second: String): Boolean {
        val normalizedFirst = normalize(first) ?: return false
        val normalizedSecond = normalize(second) ?: return false
        return normalizedFirst == normalizedSecond
    }

    fun isScheduledOn(quest: Quest, dateIso: String): Boolean {
        val targetDate = normalize(dateIso) ?: return false
        if (quest.targetDateString.isNotBlank()) {
            return normalize(quest.targetDateString) == targetDate
        }
        val date = parseExact(targetDate, ISO_PATTERN) ?: return false
        val calendar = Calendar.getInstance().apply { time = date }
        val plannerDay = when (calendar.get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> PlannerDay.MONTAG
            Calendar.TUESDAY -> PlannerDay.DIENSTAG
            Calendar.WEDNESDAY -> PlannerDay.MITTWOCH
            Calendar.THURSDAY -> PlannerDay.DONNERSTAG
            Calendar.FRIDAY -> PlannerDay.FREITAG
            Calendar.SATURDAY -> PlannerDay.SAMSTAG
            else -> PlannerDay.SONNTAG
        }
        if (plannerDay !in quest.targetDays) return false

        val interval = quest.weekInterval.coerceAtLeast(1)
        if (interval == 1) return true
        val weekOfYear = Calendar.getInstance().apply { time = date }.get(Calendar.WEEK_OF_YEAR)
        return Math.floorMod((weekOfYear - 1).toLong(), interval.toLong()) == 0L
    }

    private fun formatter(pattern: String): SimpleDateFormat =
        SimpleDateFormat(pattern, Locale.ROOT).apply {
            isLenient = false
            timeZone = TimeZone.getDefault()
        }

    private fun parseExact(value: String, pattern: String): Date? {
        val parser = formatter(pattern)
        val position = ParsePosition(0)
        val result = parser.parse(value, position)
        return result?.takeIf { position.index == value.length }
    }
}
