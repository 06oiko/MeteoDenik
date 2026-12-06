package cz.skola.meteodenik.ui.mesta

import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MeteoZaznam

data class MestoSPocasim(
    val mesto: Mesto,
    val pocasi: MeteoZaznam? = null
)

data class MestaUiState(
    val mesta: List<MestoSPocasim> = emptyList(),
    val nacitaSe: Boolean = false,
    val chyba: DuvodSelhani? = null,
    val jednotka: JednotkaTeploty = JednotkaTeploty.CELSIUS
)