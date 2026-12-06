package cz.skola.meteodenik.ui.mesta

import android.content.ContentUris
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import cz.skola.meteodenik.data.MestaKontrakt

@Composable
fun ProviderTestSekce(
    viewModel: ProviderTestViewModel = hiltViewModel()
) {
    FlowRow(
        modifier = Modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = { viewModel.otestuj() }) {
            Text("Provider: seznam")
        }
        Button(onClick = { viewModel.otestuj(ContentUris.withAppendedId(MestaKontrakt.URI_MESTA, 2L)) }) {
            Text("Provider: id 2")
        }
        Button(onClick = { viewModel.otestuj("content://${MestaKontrakt.AUTHORITY}/pocasi".toUri()) }) {
            Text("Provider: neznámé URI")
        }
    }
}