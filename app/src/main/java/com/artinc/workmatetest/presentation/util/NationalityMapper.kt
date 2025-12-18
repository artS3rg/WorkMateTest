package com.artinc.workmatetest.presentation.util

object NationalityMapper {
    private val nationalityMap = mapOf(
        "AU" to "Australia",
        "BR" to "Brazil",
        "CA" to "Canada",
        "CH" to "Switzerland",
        "DE" to "Germany",
        "DK" to "Denmark",
        "ES" to "Spain",
        "FI" to "Finland",
        "FR" to "France",
        "GB" to "United Kingdom",
        "IE" to "Ireland",
        "IR" to "Iran",
        "NO" to "Norway",
        "NL" to "Netherlands",
        "NZ" to "New Zealand",
        "TR" to "Turkey",
        "US" to "United States"
    )
    
    fun getNationalityName(code: String?): String {
        return if (code == null) {
            "Select Nationality"
        } else {
            nationalityMap[code] ?: code
        }
    }
    
    fun getAllNationalities(): List<Pair<String, String>> {
        return nationalityMap.toList().sortedBy { it.second }
    }
}

