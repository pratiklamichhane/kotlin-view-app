package com.example.q4bottom.ui

import java.text.NumberFormat
import java.util.Locale

object CountryFormatter {
    private val populationFormatter = NumberFormat.getNumberInstance(Locale.US)

    fun population(population: Long): String = populationFormatter.format(population)
}
