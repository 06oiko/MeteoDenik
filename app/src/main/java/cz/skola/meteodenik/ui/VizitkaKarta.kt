package cz.skola.meteodenik.ui

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cz.skola.meteodenik.R

@Composable
fun VizitkaKarta(
    jmeno: String,
    obor: String,
    email: String,
    modifier: Modifier = Modifier
) {
    val inicialy: String = jmeno.split(" ")
        .mapNotNull { it.firstOrNull() }
        .joinToString("")
        .uppercase()

    val avatarPopis: String = stringResource(R.string.vizitka_avatar_popis, jmeno)

    Card(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .semantics { contentDescription = avatarPopis },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = inicialy,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    modifier = Modifier.clearAndSetSemantics {}
                )
            }
            Spacer(Modifier.padding(8.dp))
            Column(
                Modifier.weight(1f)
            ) {
                Text(
                    text = jmeno,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = obor,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = stringResource(R.string.vizitka_email_popis, email),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(name = "Světlý", showBackground = true)
@Composable
private fun VizitkaKartaSvetlyPreview() {
    MaterialTheme {
        VizitkaKarta("Oleksandr Boiko", "SWI", "o_boiko@utb.cz")
    }
}

@Preview(name = "Tmavý", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun VizitkaKartaTmavyPreview() {
    MaterialTheme(colorScheme = darkColorScheme()) {
        Surface {
            VizitkaKarta("Oleksandr Boiko", "SWI", "o_boiko@utb.cz")
        }
    }
}

@Preview(name = "Velké písmo", showBackground = true, fontScale = 1.5f, widthDp = 320)
@Composable
private fun VizitkaKartaVelkePismoPreview() {
    MaterialTheme {
        VizitkaKarta(
            "Oleksandr Boiko",
            "Softwarové inženýrství",
            "oleksandr.boiko.dlouhy.email@utb.cz"
        )
    }
}