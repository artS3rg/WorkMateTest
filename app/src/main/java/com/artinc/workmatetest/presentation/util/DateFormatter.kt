package com.artinc.workmatetest.presentation.util

import java.text.SimpleDateFormat
import java.util.*

object DateFormatter {
    private val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault()).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    private val outputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    
    fun formatDate(dateString: String): String {
        return try {
            val date = inputFormat.parse(dateString)
            if (date != null) {
                outputFormat.format(date)
            } else {
                // Если не удалось распарсить, попробуем другой формат
                try {
                    val altFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault()).apply {
                        timeZone = TimeZone.getTimeZone("UTC")
                    }
                    val altDate = altFormat.parse(dateString)
                    if (altDate != null) {
                        outputFormat.format(altDate)
                    } else {
                        dateString // Возвращаем исходную строку, если не удалось распарсить
                    }
                } catch (e: Exception) {
                    dateString
                }
            }
        } catch (e: Exception) {
            dateString // Возвращаем исходную строку, если не удалось распарсить
        }
    }
}

