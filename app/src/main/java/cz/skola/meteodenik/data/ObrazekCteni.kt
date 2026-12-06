package cz.skola.meteodenik.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object ObrazekCteni {

    suspend fun nactiBitmapu(context: Context, uri: Uri): Bitmap? = withContext(Dispatchers.IO) {
        try {
            context.contentResolver.openInputStream(uri)?.use { vstup ->
                BitmapFactory.decodeStream(vstup)
            }
        } catch (e: SecurityException) {
            Log.e("Obrazek", "Chybí oprávnění k $uri", e)
            null
        } catch (e: java.io.IOException) {
            Log.e("Obrazek", "Soubor nejde otevřít: $uri", e)
            null
        }
    }
}