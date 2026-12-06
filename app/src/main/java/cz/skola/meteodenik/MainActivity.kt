package cz.skola.meteodenik

import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import cz.skola.meteodenik.navigace.MeteoDenikNavHost
import cz.skola.meteodenik.ui.theme.MeteoDenikTheme
import dagger.hilt.android.AndroidEntryPoint

private const val TAG = "Cyklus"
@AndroidEntryPoint

class MainActivity : ComponentActivity() {
    private val receiver = ZaznamUlozenReceiver { mesto ->
        Log.d(TAG, "MainActivity dostala zprávu o uložení: $mesto")
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "MainActivity  onStart")
        ContextCompat.registerReceiver(
            this,
            receiver,
            IntentFilter(ZaznamUlozenReceiver.ACTION_ZAZNAM_ULOZEN),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("Provider", "activity onCreate")
        Log.d(TAG, "MainActivity  onCreate   (savedInstanceState = $savedInstanceState)")
        enableEdgeToEdge()
        setContent {
            MeteoDenikTheme {
                MeteoDenikNavHost()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "MainActivity  onDestroy")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "MainActivity onRestart")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "MainActivity onStop")
        unregisterReceiver(receiver)
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "MainActivity onPause")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "MainActivity onResume")
    }
}

@Composable
fun MeteoScreen(modifier: Modifier = Modifier) {
    var writed by remember { mutableStateOf(false) }

    Column(modifier.padding(16.dp)) {
        if(writed) {
            Text(
                text = stringResource(R.string.text_after_click),
                color = MaterialTheme.colorScheme.primary
            )
        } else {
            Text(
                text = stringResource(R.string.start_text),
                color = MaterialTheme.colorScheme.primary
            )
        }

        Button(onClick = { writed = true }) {
            Text(
                text = stringResource(R.string.action_change_text)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MeteoDisplayPreview(modifier: Modifier = Modifier) {
    MeteoDenikTheme {
//        CitiesListScreen()
    }
}