package com.example.ui

import android.content.Context
import com.example.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object DateFormatter {
  private val vietnameseLocale: Locale = Locale.forLanguageTag("vi-VN")

  fun formatHeaderDate(nowMillis: Long = System.currentTimeMillis()): String {
    val formatter = SimpleDateFormat("EEEE, d 'tháng' M", vietnameseLocale)
    val raw = formatter.format(Date(nowMillis))
    return raw.replaceFirstChar { char ->
      if (char.isLowerCase()) char.titlecase(vietnameseLocale) else char.toString()
    }
  }

  fun formatTaskTimestamp(context: Context, timestampMillis: Long): String {
    val timeFormatter = SimpleDateFormat("HH:mm", vietnameseLocale)
    val timeText = timeFormatter.format(Date(timestampMillis))

    val taskCal = Calendar.getInstance().apply { timeInMillis = timestampMillis }
    val todayCal = Calendar.getInstance()

    val isSameDay =
      taskCal.get(Calendar.YEAR) == todayCal.get(Calendar.YEAR) &&
        taskCal.get(Calendar.DAY_OF_YEAR) == todayCal.get(Calendar.DAY_OF_YEAR)
    if (isSameDay) {
      return context.getString(R.string.time_today_format, timeText)
    }

    val yesterdayCal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
    val isYesterday =
      taskCal.get(Calendar.YEAR) == yesterdayCal.get(Calendar.YEAR) &&
        taskCal.get(Calendar.DAY_OF_YEAR) == yesterdayCal.get(Calendar.DAY_OF_YEAR)
    if (isYesterday) {
      return context.getString(R.string.time_yesterday_format, timeText)
    }

    val dateFormatter = SimpleDateFormat("dd/MM • HH:mm", vietnameseLocale)
    return dateFormatter.format(Date(timestampMillis))
  }
}
