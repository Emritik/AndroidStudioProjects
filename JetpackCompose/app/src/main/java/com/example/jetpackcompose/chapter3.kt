package com.example.jetpackcompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Contact(
    val name:String,
    val phoneNumber : String
)

@Composable
fun chapter3() {
    val contacts = remember {
        listOf(
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),

            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
            Contact(
                name = "Ritik Sharma",
                phoneNumber = "8755586641"
            ),
        )
    }
//    \* LazyColumn *\
    LazyRow  (
        modifier = Modifier.fillMaxSize(),
        verticalAlignment =  Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        items(contacts) { contact ->

            Card (
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Column {
                    Text( text = contact.name)
//                    Spacer(modifier = Modifier.height(1.dp))
                    Text( text = contact.phoneNumber)
                }
            }

        }
    }
}