package cl.unab.inventarioapp.utils

import java.text.NumberFormat
import java.util.Locale

fun Int.toCLPFormat(): String {
    val chileLocale = Locale.Builder()
        .setLanguage("es")
        .setRegion("CL")
        .build()

    val currencyFormat = NumberFormat.getCurrencyInstance(chileLocale)
    return currencyFormat.format(this)
}