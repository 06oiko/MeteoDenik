package cz.skola.meteodenik.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.toRoute
import cz.skola.meteodenik.data.MeteoRepository
import cz.skola.meteodenik.data.VysledekSite
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MeteoZaznam
import cz.skola.meteodenik.navigace.Detail
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailUiState(
    val mesto: Mesto? = null,
    val pocasi: MeteoZaznam? = null
)

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    repository: MeteoRepository
) : ViewModel() {

    private val argumenty: Detail = savedStateHandle.toRoute()

    val uiState: StateFlow<DetailUiState> = repository.sledujMesta()
        .map { seznam ->
            val radek = seznam.firstOrNull { it.mesto.id == argumenty.mestoId }
            DetailUiState(mesto = radek?.mesto, pocasi = radek?.pocasi)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState())
}