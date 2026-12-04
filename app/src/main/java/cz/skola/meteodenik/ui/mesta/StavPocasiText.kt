package cz.skola.meteodenik.ui.mesta

import androidx.annotation.StringRes
import cz.skola.meteodenik.R
import cz.skola.meteodenik.model.StavPocasi

@StringRes
fun StavPocasi.textProUzivatele() : Int = when(this) {
    StavPocasi.JASNO -> R.string.stav_jasno
    StavPocasi.POLOJASNO -> R.string.stav_polojasno
    StavPocasi.MRHOLENI -> R.string.stav_mrholeni
    StavPocasi.PREHANKY -> R.string.stav_prehanky
    StavPocasi.ZATAZENO -> R.string.stav_zatazeno
    StavPocasi.MLHA -> R.string.stav_mlha
    StavPocasi.DEST -> R.string.stav_dest
    StavPocasi.SNEZENI -> R.string.stav_snezeni
    StavPocasi.BOURKA -> R.string.stav_bourka
    StavPocasi.NEZNAMY -> R.string.stav_neznamy
}