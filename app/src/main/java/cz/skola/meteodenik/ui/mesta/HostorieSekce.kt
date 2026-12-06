package cz.skola.meteodenik.ui.mesta

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.skola.meteodenik.R

@Composable
fun HistorieSekce(
    viewModel: HistorieViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val stav by viewModel.stav.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Button(
            onClick = viewModel::nactiHistorii,
            enabled = !stav.nacitaSe
        ) {
            Text(
                text = stringResource(R.string.nacti_historii)
            )
        }

        when {
            stav.nacitaSe -> CircularProgressIndicator(modifier = Modifier.padding(top = 8.dp))
            stav.chyba != null -> Text(
                text = stringResource(R.string.historie_chyba, stav.chyba.orEmpty()),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
            stav.hodnoty.isNotEmpty() -> Text(
                text = stav.hodnoty.joinToString(" · ") { "%.1f °C".format(it) },
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}