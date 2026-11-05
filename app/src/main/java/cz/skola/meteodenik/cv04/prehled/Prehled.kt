package cz.skola.meteodenik.cv04.prehled

data class Mesto(val nazev: String, val teplota: Double)

fun Mesto.popis(): String = "$nazev: $teplota C"

sealed interface PrehledState {
    data object Nacita: PrehledState
    data object Chyba: PrehledState
    data object Prazdno: PrehledState
    data class Hotovo(val mesta: List<Mesto>): PrehledState
}
fun textStavu(state: PrehledState): String = when (state) {
    PrehledState.Nacita -> "Načítám…"
    PrehledState.Chyba -> "Chyba"
    PrehledState.Prazdno -> "Nic tu není"
    is PrehledState.Hotovo -> "Měst: ${state.mesta.size}"
}

class Prehled(private val mesta: List<Mesto>) {
    val state: PrehledState
        get() = if (mesta.isEmpty()) PrehledState.Prazdno else PrehledState.Hotovo(mesta)

    fun nejteplejsi(): Mesto? = mesta.maxByOrNull { it.teplota }

    fun vypis() {
        mesta.forEach { println(it.popis()) }
        println(textStavu(state))
        nejteplejsi()?.let { println("Nejteplejsi: ${it.nazev} (${it.teplota} C)") }
    }
}

fun main() {
    Prehled(listOf(Mesto("Zlín", 21.4), Mesto("Brno", 23.0), Mesto("Otrokovice", 20.9))).vypis()
}
