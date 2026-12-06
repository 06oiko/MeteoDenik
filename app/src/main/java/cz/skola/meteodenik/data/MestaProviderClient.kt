package cz.skola.meteodenik.data

import android.content.Context
import android.database.Cursor
import android.net.Uri
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MestaProviderKlient @Inject constructor(
    @ApplicationContext private val context: Context
) {
    suspend fun precti(uri: Uri): List<MestoZProvideru> = withContext(Dispatchers.IO) {
        val sloupce = arrayOf(
            MestaKontrakt.SLOUPEC_ID,
            MestaKontrakt.SLOUPEC_NAZEV,
            MestaKontrakt.SLOUPEC_TEPLOTA
        )
        val kurzor = context.contentResolver.query(uri, sloupce, null, null, null)
            ?: return@withContext emptyList()

        kurzor.use {
            val mesta = mutableListOf<MestoZProvideru>()
            while (kurzor.moveToNext()) {
                mesta += prectiRadek(kurzor)
            }
            mesta
        }
    }

    private fun prectiRadek(kurzor: Cursor): MestoZProvideru {
        val id = kurzor.getLong(kurzor.getColumnIndexOrThrow(MestaKontrakt.SLOUPEC_ID))
        val nazev = kurzor.getString(kurzor.getColumnIndexOrThrow(MestaKontrakt.SLOUPEC_NAZEV))

        val sloupecTeploty = kurzor.getColumnIndexOrThrow(MestaKontrakt.SLOUPEC_TEPLOTA)

        val teplota = if (kurzor.isNull(sloupecTeploty)) null
        else kurzor.getDouble(sloupecTeploty)

        return MestoZProvideru(id, nazev, teplota)
    }

    fun typ(uri: Uri): String? = context.contentResolver.getType(uri)
}
