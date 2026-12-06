package cz.skola.meteodenik.ui.mesta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.work.WorkManager
import cz.skola.meteodenik.R
import cz.skola.meteodenik.prace.Planovac

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeznamMestObrazovka(
    onMestoKliknuto: (Int) -> Unit,
    viewModel: MestaViewModel = hiltViewModel()
) {
    val stav by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val workInfos by remember(context) {
        WorkManager.getInstance(context).getWorkInfosForUniqueWorkFlow(Planovac.JMENO_HISTORIE)
    }.collectAsStateWithLifecycle(initialValue = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(
                    text = stringResource(R.string.seznam_titulek),
                    style = MaterialTheme.typography.headlineSmall)
                },
                actions = {
                    TlacitkoExportCsv(mesta = stav.mesta)
                }
            )
        }
    ) { insety ->
        Column(modifier = Modifier.padding(insety)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { viewModel.obnov(vynutit = true) }) {
                    Text(stringResource(R.string.akce_obnovit))
                }
                TextButton(onClick = viewModel::prepniJednotku) {
                    Text(stringResource(R.string.prepnout_jednotky))
                }

                Button(onClick = { Thread.sleep(12000) }) { Text("Zablokuj 12 s") }
            }

            FlowRow(
                modifier = Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { Planovac.naplanujDenniAktualizaci(context) }) { Text("Naplánovat aktualizaci") }
                Button(onClick = { Planovac.aktualizujHned(context) }) { Text("Aktualizovat hned") }
                Button(onClick = { Planovac.naplanujHistorii(context, "Zlín") }) { Text("Naplánovat historii") }
            }

            Text(
                text = stringResource(
                    R.string.stav_ulohy,
                    workInfos.firstOrNull()?.state?.name ?: stringResource(R.string.stav_ulohy_zadny)
                ),
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            HistorieSekce()

            ProviderTestSekce()

            SeznamMestObsah(
                stav = stav,
                onZkusitZnovu = { viewModel.obnov(vynutit = true) },
                onMestoKliknuto = onMestoKliknuto
            )
        }
    }
}