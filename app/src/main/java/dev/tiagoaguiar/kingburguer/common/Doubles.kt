package dev.tiagoaguiar.kingburguer.common

import java.text.NumberFormat
import java.util.Locale

fun Double.currency(): String { //Função para formatar o valor em moeda
    val formatter = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
    return formatter.format(this)
}