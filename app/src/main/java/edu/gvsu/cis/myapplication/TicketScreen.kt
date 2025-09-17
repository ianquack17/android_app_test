package edu.gvsu.cis.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier


@Composable
fun TicketScreen(vm: TicketViewModel, modifier: Modifier = Modifier) {
    var numTix by remember { mutableStateOf("")}
 //   var canBuy by remember {mutableStateOf(true)}
    val availableTicket by vm.availableTickets.collectAsState()
 //   if (numTix.length == 0) canBuy = true
 //   else canBuy = numTi.toInt() <= availableTicket
    Column(modifier = modifier) {
        Text("Available ticket ${availableTicket}")
        OutlinedTextField(
            onValueChange = {numTix = it},
            value = numTix
        )
        Button(
            onClick = {
                vm.purchaseTickets(numTix.toInt())
            },
        ) {
            Text("Buy")
        }
    }
}
