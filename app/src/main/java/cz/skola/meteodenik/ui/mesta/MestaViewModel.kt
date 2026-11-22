package cz.skola.meteodenik.ui.mesta

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.skola.meteodenik.data.MestaZdroj
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val KLIC_VYBRANE_MESTO = "vybraneMestoId"

class MestaViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val vybraneMestoId: StateFlow<Int?> =
        savedStateHandle.getStateFlow<Int?>(KLIC_VYBRANE_MESTO, null)

    private val _uiState = MutableStateFlow(MestaUiState())

    val uiState: StateFlow<MestaUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(MestaZdroj.mesta, vybraneMestoId) { seznam, vybraneId ->
                MestaUiState(mesta = seznam, vybraneMestoId = vybraneId)
            }.collect { novyStav ->
                _uiState.value = novyStav
            }
        }
    }

    fun vyberMesto(id: Int) {
        savedStateHandle[KLIC_VYBRANE_MESTO] = id
    }

    fun pridejMesto(nazev: String) {
        if (nazev.isBlank()) return
        MestaZdroj.pridej(nazev.trim())
    }

    fun smazMesto(id: Int) {
        MestaZdroj.smaz(id)
        if (vybraneMestoId.value == id) {
            savedStateHandle[KLIC_VYBRANE_MESTO] = null
        }
    }

    override fun onCleared() {
        super.onCleared()
        Log.d("Stav", "onCleared")
    }
}