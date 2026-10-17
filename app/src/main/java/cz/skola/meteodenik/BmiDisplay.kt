package cz.skola.meteodenik

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class BmiInput(
    val weight: String = "",
    val height: String = ""
)

@Composable
fun BmiScreen(modifier: Modifier = Modifier) {
    var input by remember { mutableStateOf(BmiInput()) }
    var submitted by remember { mutableStateOf(false) }
    var bmi by remember { mutableStateOf<Double?>(null) }

    val weightError = validateInput(input.weight)
    val heightError = validateInput(input.height)

    val isValid = weightError == null && heightError == null

    Column(
        modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BmiForm(
            input = input,
            weightError = if(submitted) weightError else null,
            heightError = if(submitted) heightError else null,
            onInputChange = { input = it; bmi = null },
            onCalculate = {
                submitted = true
                bmi = if(isValid) {
                    calculateBMI(
                        height = parseNumber(input.height)!!,
                        weight = parseNumber(input.weight)!!
                    )
                } else {
                    null
                }
            }
        )
        bmi?.let { BmiResult(it) }
    }
}

@Composable
fun BmiForm(
    input: BmiInput,
    @StringRes weightError: Int?,
    @StringRes heightError: Int?,
    onInputChange: (BmiInput) -> Unit,
    onCalculate: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.bmi_calculator),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        OutlinedTextField(
            value = input.weight,
            onValueChange = { onInputChange(input.copy(weight = it)) },
            label = {
                Text(
                    text = stringResource(R.string.weight)
                )
            },
            isError = weightError != null,
            supportingText = {
                if(weightError != null) {
                    Text(
                        text = stringResource(weightError)
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = input.height,
            onValueChange = { onInputChange(input.copy(height = it)) },
            label = {
                Text(
                    text = stringResource(R.string.height)
                )
            },
            isError = heightError != null,
            supportingText = {
                if(heightError != null) {
                    Text(
                        text = stringResource(heightError)
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = onCalculate,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.bmi_calculate)
            )
        }
    }
}

@Composable
fun BmiResult(result: Double, modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.bmi_result, result),
        style = MaterialTheme.typography.headlineMedium,
        modifier = modifier
    )
}

@StringRes
fun validateInput(text: String): Int? {
    val number = parseNumber(text)
    return when {
        text.isBlank() -> R.string.error_empty
        number == null -> R.string.error_not_number
        number <= 0 -> R.string.error_not_positive
        else -> null
    }
}

fun calculateBMI(height: Double, weight: Double): Double {
    val m = height / 100
    return weight / (m * m)
}

fun parseNumber(value: String): Double? {
    return value.replace(",", ".").toDoubleOrNull()
}

@Preview(showBackground = true)
@Composable
fun BmiScreenPreview() {
    BmiScreen()
}