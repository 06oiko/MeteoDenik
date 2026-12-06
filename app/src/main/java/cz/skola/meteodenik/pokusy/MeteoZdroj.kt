package cz.skola.meteodenik.pokusy

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.random.Random

class MeteoZdroj(
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun teplotaPro(nazevMesta: String): Double = withContext(ioDispatcher) {
        delay(1200)
        if (Random.nextInt(5) == 0) error("Server neodpověděl")
        Random.nextDouble(-8.0, 31.0)
    }
}