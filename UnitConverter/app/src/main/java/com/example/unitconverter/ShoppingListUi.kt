package com.example.unitconverter

import androidx.benchmark.perfetto.ExperimentalPerfettoCaptureApi
import androidx.benchmark.perfetto.PerfettoConfig.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.Icon
import androidx.compose.material3.TextButton
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.identity.cbor.Uint
import androidx.compose.material3.OutlinedTextField

data class ShoppingItems(
    val id : Int,
    val name : String,
    val quantity : Int,
    val isEditing : Boolean = false,
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPerfettoCaptureApi::class)
@Composable
fun ShoppingListUi() {

    var shoppingItems by remember { mutableStateOf(emptyList<ShoppingItems>()) }
    var newItemName by remember { mutableStateOf("") }
    var newItemQuantity by remember { mutableStateOf(1) }
    var showDialog by remember { mutableStateOf(false) }

    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text("ShoppingList")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showDialog = true
                }
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Items")
            }
        }
    ) {
        innerPadding ->

        Column (
            Modifier.fillMaxSize().padding(innerPadding)
        ) {
            if(showDialog){
                AddItemDialogs(
                    itemName = newItemName,
                    itemQuantity = newItemQuantity.toString(),
                    onItemNameChange = {newItemName = it},
                    onItemQuantityChange = {newItemQuantity = it.toIntOrNull()?: 1},
                    onDismiss = { showDialog = false},
                    onConfirm = {
                        val quantity = newItemQuantity.toInt()?: 1
                        shoppingItems = shoppingItems + ShoppingItem(
                            id = shoppingItems.size + 1,
                            name = newItemName,
                            quantity = quantity
                        )
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalPerfettoCaptureApi::class)
@Composable
fun AddItemDialogs(
    itemName : String,
    itemQuantity : String,
    onItemNameChange : (String) -> Uint,
    onItemQuantityChange : (String) -> Uint,
    onDismiss : () -> Uint,
    onConfirm : () -> Uint
) {

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {Text("Add new Item")},
        text ={
            Column {
                OutlinedTextField(
                    value = itemName,
                    onValueChange = onItemNameChange,
                    label = {Text("Item Name")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = itemQuantity,
                    onValueChange = onItemQuantityChange,
                    label = {Text("Item Quantity")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Add")
            }
        }
    )

}




