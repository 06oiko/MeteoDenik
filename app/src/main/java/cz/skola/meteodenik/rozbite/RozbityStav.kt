package cz.skola.meteodenik.rozbite

// ZÁMĚRNĚ ROZBITÝ KÓD — čtyři chyby, každá jiného druhu.

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.navigace.Detail
import cz.skola.meteodenik.navigace.Seznam
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class RozbityUiState(
    val mesta: List<Mesto> = emptyList()
)

class RozbityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RozbityUiState())
    val uiState: StateFlow<RozbityUiState> = _uiState.asStateFlow()

    fun nacti() {
        _uiState.value = RozbityUiState(
            mesta = listOf(
                Mesto(1, "Zlín", 21.4),
                Mesto(2, "Brno", 23.1)
            )
        )
    }

    fun vymazat() {
        _uiState.value = RozbityUiState()
    }
}

@Composable
fun RozbityGraf() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Seznam) {
        composable<Seznam> { RozbitySeznam(navController) }
        composable<Detail> { zapisZasobniku ->
            val detail = zapisZasobniku.toRoute<Detail>()
            Text(
                text = "Detail ${detail.mestoId}",
                modifier = Modifier
                    .safeDrawingPadding()
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun RozbitySeznam(navController: NavHostController) {
    val viewModel: RozbityViewModel = viewModel()
    val stav by viewModel.uiState.collectAsStateWithLifecycle()

    var pocetOtevreni by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        Text("Otevřeno detailů: $pocetOtevreni")
        Button(onClick = { viewModel.nacti() }) { Text("Načíst") }
        Button(onClick = { viewModel.vymazat() }) { Text("Vymazat") }

        stav.mesta.forEach { mesto ->
            Text(
                text = mesto.nazev,
                modifier = Modifier
                    .clickable {
                        pocetOtevreni++
                        navController.navigate(Detail(mestoId = mesto.id))
                    }
                    .padding(vertical = 12.dp)
            )
        }
    }
}