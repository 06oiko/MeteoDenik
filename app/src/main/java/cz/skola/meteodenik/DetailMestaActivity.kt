package cz.skola.meteodenik

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import cz.skola.meteodenik.ui.DetailScreen
import cz.skola.meteodenik.ui.theme.MeteoDenikTheme
import cz.skola.meteodenik.R

private const val TAG: String = "Cyklus"

class DetailMestaActivity : ComponentActivity() {

    companion object {
        const val EXTRA_MESTO = "cz.skola.meteodenik.extra.MESTO"
        const val EXTRA_TEPLOTA = "cz.skola.meteodenik.extra.TEPLOTA"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "DetailMestaActivity onCreate")

        val mesto = intent.getStringExtra(EXTRA_MESTO) ?: getString(R.string.mesto_nezname)
        val teplota = intent.getDoubleExtra(EXTRA_TEPLOTA, Double.NaN)

        setContent {
            MeteoDenikTheme {
                DetailScreen(mesto = mesto, teplota = teplota)
                }
            }
        }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "DetailMestaActivity onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "DetailMestaActivity onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "DetailMestaActivity onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "DetailMestaActivity onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "DetailMestaActivity onDestroy")
    }
}