package cz.skola.meteodenik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import cz.skola.meteodenik.ui.theme.MeteoDenikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeteoDenikTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column() {
                        MeteoScreen(modifier = Modifier.padding(innerPadding))
                        BmiScreen(modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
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