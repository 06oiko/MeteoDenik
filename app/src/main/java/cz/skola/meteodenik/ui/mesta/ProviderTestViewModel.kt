package cz.skola.meteodenik.ui.mesta

import android.content.ContentUris
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.skola.meteodenik.data.MestaKontrakt
import cz.skola.meteodenik.data.MestaProviderKlient
import cz.skola.meteodenik.data.MestoZProvideru
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

data class ProviderTestStav(
    val mesta: List<MestoZProvideru> = emptyList(),
    val chyba: String? = null
)

@HiltViewModel
class ProviderTestViewModel @Inject constructor(
    private val klient: MestaProviderKlient
) : ViewModel() {

    private val _stav = MutableStateFlow(ProviderTestStav())
    val stav: StateFlow<ProviderTestStav> = _stav.asStateFlow()

    fun otestuj(uri: Uri = MestaKontrakt.URI_MESTA) {
        viewModelScope.launch {
            _stav.value = try {
                Log.d("Provider", "Typ: ${klient.typ(uri)}")
                Log.d("Provider", "Typ /3: ${klient.typ(ContentUris.withAppendedId(MestaKontrakt.URI_MESTA, 3L))}")
                Log.d("Provider", "Seznam přes resolver: ${klient.precti(uri)}")
                ProviderTestStav(mesta = klient.precti(uri))
            } catch (e: CancellationException) {
                throw e
            } catch (e: IllegalArgumentException) {
                ProviderTestStav(chyba = e.message)
            }
        }
    }
}
