package com.example.unitconverter


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Preview
@Composable
fun UnitConvertUi() {
    var inputValue by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("") }

    var inputUnit by remember { mutableStateOf("Meters") }
    var outputUnit by remember { mutableStateOf("Meters") }

    var isInputExpanded by remember { mutableStateOf(false) }
    var isOutputExpanded by remember { mutableStateOf(false) }

    var inputConversationFactor by remember { mutableStateOf(1.0) }
    var outputConversationFactor by remember { mutableStateOf(1.0) }

    fun convertUnits(){
        val input = inputValue.toDoubleOrNull()?: 0.0
        val result = ((input * inputConversationFactor / outputConversationFactor) * 100).roundToInt() /100.0
        outputValue = result.toString()
    }




    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        Text(
            text="Unit Converter",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = inputValue,
            onValueChange = {
                inputValue = it
                convertUnits()
            },
            label = {
                Text(text = " Enter Value ")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Row (
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DropDownButton(
                label = inputUnit,
                expanded =  isInputExpanded,
                onExpendedChange = {isInputExpanded = it},
                onOptionSelected = {unit, factor ->
                    inputUnit = unit
                    inputConversationFactor = factor
                    convertUnits()
                }
            )

            Spacer(Modifier.height(16.dp))

            DropDownButton(
                label = outputUnit,
                expanded =  isOutputExpanded,
                onExpendedChange = { isOutputExpanded = it},
                onOptionSelected = {unit, factor ->
                    outputUnit = unit
                    outputConversationFactor = factor
                    convertUnits()
                }
            )

        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Result : $outputValue $outputUnit",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

    }
}

@Composable
fun DropDownButton(
    label : String,
    expanded : Boolean,
    onExpendedChange : (Boolean) -> Unit,
    onOptionSelected : (String, Double) -> Unit,

) {

    Box () {
        Button(
            onClick = {
                onExpendedChange(!expanded)
            },
            modifier = Modifier.wrapContentSize()
        ) {
            Text(text = label)
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                modifier = Modifier.rotate(if (expanded) 180f else 0f)
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                onExpendedChange(false)
            }
        ) {
            listOf (
                "Centimeters" to 0.01,
                "Meters" to 1.0,
                "feet" to 0.3048,
                "Millimeters" to 0.001,
            ).forEach { (unit, factor) ->
                DropdownMenuItem(
                    text = {
                        Text(text = unit)
                    },
                    onClick = {
                        onExpendedChange(false)
                        onOptionSelected(unit, factor)
                    }
                )
            }
        }
    }
}