package cz.skola.meteodenik.ui.mesta

import android.content.ContentUris
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.skola.meteodenik.R
import cz.skola.meteodenik.data.MestaKontrakt

@Composable
fun ProviderTestSekce(
    viewModel: ProviderTestViewModel = hiltViewModel()
) {

    val stav by viewModel.stav.collectAsStateWithLifecycle()

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { viewModel.otestuj() }) {
                Text(stringResource(R.string.provider_vsechna))
            }
            Button(onClick = { viewModel.otestuj(ContentUris.withAppendedId(MestaKontrakt.URI_MESTA, 2L)) }) {
                Text(stringResource(R.string.provider_mesto_2))
            }
            Button(onClick = { viewModel.otestuj("content://${MestaKontrakt.AUTHORITY}/pocasi".toUri()) }) {
                Text(stringResource(R.string.provider_neznama))
            }
        }

        stav.chyba?.let { Text(it) }

        stav.mesta.forEach { mesto ->
            val teplota = mesto.teplota
            Text(
                if (teplota != null) stringResource(R.string.provider_radek_teplota, mesto.id, mesto.nazev, teplota)
                else stringResource(R.string.provider_radek_bez_mereni, mesto.id, mesto.nazev)
            )
        }
    }
}