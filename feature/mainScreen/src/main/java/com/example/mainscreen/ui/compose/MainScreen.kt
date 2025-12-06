package com.example.mainscreen.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mainscreen.R

@Composable
fun MainScreen(
    selectedGender: String,
    selectedCountry: String,
    onGenderSelected: (String) -> Unit,
    onCountrySelected: (String) -> Unit,
    onButtonNextClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        EditDataComponent(
            selectedGender = selectedGender,
            selectedCountry = selectedCountry,
            onGenderSelected = onGenderSelected,
            onCountrySelected = onCountrySelected
        )

        ButtonNext(onClick = onButtonNextClick)
    }
}

@Composable
private fun EditDataComponent(
    selectedGender: String,
    selectedCountry: String,
    onGenderSelected: (String) -> Unit,
    onCountrySelected: (String) -> Unit
) {
    val genderOptions = listOf(
        stringResource(R.string.gender_male),
        stringResource(R.string.gender_female),
    )

    val countryOptions = listOf(
        stringResource(R.string.country_au),
        stringResource(R.string.country_br),
        stringResource(R.string.country_ca),
        stringResource(R.string.country_ch),
        stringResource(R.string.country_de),
        stringResource(R.string.country_dk),
        stringResource(R.string.country_es),
        stringResource(R.string.country_fi),
        stringResource(R.string.country_fr),
        stringResource(R.string.country_gb),
        stringResource(R.string.country_ie),
        stringResource(R.string.country_in),
        stringResource(R.string.country_ir),
        stringResource(R.string.country_mx),
        stringResource(R.string.country_nl),
        stringResource(R.string.country_no),
        stringResource(R.string.country_nz),
        stringResource(R.string.country_rs),
        stringResource(R.string.country_tr),
        stringResource(R.string.country_ua),
        stringResource(R.string.country_us),
    )

    Column(Modifier.padding(16.dp)) {

        SelectableDropdown(
            label = stringResource(R.string.view_text_select_gender),
            options = genderOptions,
            selectedOption = selectedGender,
            onOptionSelected = onGenderSelected
        )

        SelectableDropdown(
            label = stringResource(R.string.view_text_select_country),
            options = countryOptions,
            selectedOption = selectedCountry,
            onOptionSelected = onCountrySelected
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SelectableDropdown(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(
            modifier = Modifier.padding(vertical = 16.dp),
            text = label
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {

            TextField(
                value = selectedOption,
                onValueChange = {},
                readOnly = true,
                label = { Text(label) },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onOptionSelected(option)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ButtonNext(onClick: () -> Unit) {
    Button(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        onClick = onClick,
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text = stringResource(R.string.button_next_search))
    }
}
