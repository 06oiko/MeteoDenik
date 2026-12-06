package cz.skola.meteodenik.data

import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MeteoZaznam
import cz.skola.meteodenik.model.NalezeneMesto
import cz.skola.meteodenik.ui.mesta.MestoSPocasim
import kotlinx.coroutines.flow.Flow

interface MeteoRepository {

    fun sledujMesta(): Flow<List<MestoSPocasim>>
    suspend fun obnovPocasi(vynutit: Boolean = false): DuvodSelhani?
    suspend fun pridejMesto(nalezene: NalezeneMesto)
    suspend fun smazMesto(mesto: Mesto)
    suspend fun najdiMesta(dotaz: String): VysledekSite<List<NalezeneMesto>>
}