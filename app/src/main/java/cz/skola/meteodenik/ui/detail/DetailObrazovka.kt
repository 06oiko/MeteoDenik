package cz.skola.meteodenik.ui.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.skola.meteodenik.R
import cz.skola.meteodenik.ui.mesta.ObrazekMestaViewModel
import cz.skola.meteodenik.ui.mesta.VyberObrazkuProMesto
import cz.skola.meteodenik.ui.mesta.textProUzivatele
import java.time.format.DateTimeFormatter

@Composable
fun DetailObrazovka(
    onZpet: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel(),
    obrazekVm: ObrazekMestaViewModel = hiltViewModel()
) {
    val stav by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold { insety ->
        Column(modifier = Modifier.padding(insety).padding(16.dp)) {
            Text(
                text = stav.mesto?.nazev ?: stringResource(R.string.mesto_nezname),
                style = MaterialTheme.typography.headlineMedium
            )

            stav.pocasi?.let{
                Text(
                    text = stringResource(
                        R.string.pocasi_souhrn, it.teplotaC,
                        stringResource(it.stav.textProUzivatele())),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = stringResource(
                        R.string.detail_vlhkost, it.vlhkostProcent
                    )
                )
                Text(
                    text = stringResource(
                        R.string.detail_vitr, it.rychlostVetruKmH
                    )
                )
                Text(
                    text = stringResource(
                        R.string.detail_cas_mereni,
                        it.cas.format(DateTimeFormatter.ofPattern("d. M. yyyy HH:mm"))
                    )
                )
            } ?: Text(stringResource(R.string.teplota_chybi))

            stav.mesto?.let {
                val adresa by remember(it.id) { obrazekVm.adresa(it.id) }
                    .collectAsStateWithLifecycle(initialValue = null)

                VyberObrazkuProMesto(
                    ulozenaAdresa = adresa,
                    onVybrano = { uri -> obrazekVm.uloz(it.id, uri.toString()) }
                )
            }

            Button(onClick = onZpet, modifier = Modifier.padding(top = 24.dp)) {
                Text(stringResource(R.string.zpet))
            }
        }
    }
}