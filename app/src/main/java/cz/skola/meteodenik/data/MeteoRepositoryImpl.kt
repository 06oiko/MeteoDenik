package cz.skola.meteodenik.data

import android.util.Log
import cz.skola.meteodenik.data.local.MestoDao
import cz.skola.meteodenik.data.local.MestoEntity
import cz.skola.meteodenik.data.local.ZaznamEntity
import cz.skola.meteodenik.data.local.doDomeny
import cz.skola.meteodenik.data.remote.GeoApi
import cz.skola.meteodenik.data.remote.MeteoApi
import cz.skola.meteodenik.data.remote.toDomain
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.NalezeneMesto
import cz.skola.meteodenik.ui.mesta.MestoSPocasim
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MeteoRepositoryImpl @Inject constructor(
    private val meteoApi: MeteoApi,
    private val geoApi: GeoApi,
    private val dao: MestoDao
) : MeteoRepository {
    override fun sledujMesta(): Flow<List<MestoSPocasim>> =
        dao.sledujMestaSMerenimi().map { radky -> radky.map { it.doDomeny() } }

    override suspend fun obnovPocasi(vynutit: Boolean): DuvodSelhani? {
        Log.d("Vlakna", "obnovPocasi(): ${Thread.currentThread().name}")

        if (dao.nactiMesta().isEmpty()) {     // DOČASNĚ – dokud nemáte přidávání měst
            listOf(
                MestoEntity(nazev = "Zlín", sirka = 49.2265, delka = 17.6683),
                MestoEntity(nazev = "Brno", sirka = 49.1951, delka = 16.6068),
                MestoEntity(nazev = "Praha", sirka = 50.0755, delka = 14.4378),
                MestoEntity(nazev = "Ostrava", sirka = 49.8209, delka = 18.2625),
                MestoEntity(nazev = "Olomouc", sirka = 49.5938, delka = 17.2509),
                MestoEntity(nazev = "Otrokovice", sirka = 49.2093, delka = 17.5307)
            ).forEach { dao.vlozMesto(it) }
        }

        var prvniChyba: DuvodSelhani? = null
        for (mesto in dao.nactiMesta()) {
            when (val v = bezpecneVolani {
                meteoApi.aktualniPocasi(sirka = mesto.sirka, delka = mesto.delka).toDomain()
            }) {
                is VysledekSite.Uspech -> {
                    val z = v.data
                    dao.ulozZaznam(
                        ZaznamEntity(
                            mestoId = mesto.id,
                            zmerenoV = z.cas,
                            teplotaC = z.teplotaC,
                            vlhkostProcent = z.vlhkostProcent,
                            rychlostVetruKmH = z.rychlostVetruKmH,
                            kodStavu = z.stav.name
                        )
                    )
                }
                is VysledekSite.Selhani ->
                    if (prvniChyba == null) prvniChyba = v.duvod
            }
        }
        return prvniChyba
    }

    override suspend fun pridejMesto(nalezene: NalezeneMesto) {
        dao.vlozMesto(MestoEntity(nazev = nalezene.nazev, sirka = nalezene.sirka, delka = nalezene.delka))
    }

    override suspend fun smazMesto(mesto: Mesto) =
        dao.smazMesto(MestoEntity(mesto.id, mesto.nazev, mesto.sirka, mesto.delka))

    override suspend fun najdiMesta(dotaz: String): VysledekSite<List<NalezeneMesto>> =
        bezpecneVolani { geoApi.najdiMesta(nazev = dotaz).results.map { it.toDomain() } }
}