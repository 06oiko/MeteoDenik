package cz.skola.meteodenik.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cz.skola.meteodenik.R

private const val TAG: String = "Cyklus"

@Composable
fun DetailScreen(mesto: String, teplota: Double) {
    Scaffold { insety ->
        Column(modifier = Modifier.padding(insety).padding(16.dp)) {
            Text(text = mesto, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = if(teplota.isNaN()){
                    stringResource(R.string.teplota_chybi)
                } else {
                    stringResource(R.string.teplota_format, teplota)
                }
            )
            ShareButton(mesto = mesto, teplota = teplota)
        }
    }
}

@Composable
fun ShareButton(mesto: String, teplota: Double) {
    val context = LocalContext.current
    val text = stringResource(R.string.sdileny_text, mesto, teplota)

    Button(onClick = {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }

        try {
            context.startActivity(Intent.createChooser(sendIntent, null))
        } catch (e: ActivityNotFoundException) {
            Log.w(TAG, "Na tomto zařizeni není nic, co by mohlo přijmout text", e)
        }
    }) {
        Text(stringResource(R.string.sdilet_zaznam))
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    ShareButton("test", 22.1)
}