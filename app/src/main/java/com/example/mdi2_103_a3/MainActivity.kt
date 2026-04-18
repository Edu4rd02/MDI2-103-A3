package com.example.mdi2_103_a3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //Challenge 1
        setContent {
            MaterialTheme {
                RestaurantScreen()
            }
        }
    }
}

//Challenge 1
@Composable
fun RestaurantScreen(){
    //Challenge 2
    //Array
    val vipCustomers = arrayOf("Mario","Juan","Esteban")
    //Queue
    val waitingList = remember { mutableStateListOf<String>() }
    //Stack
    val seatedHistory = remember { mutableStateListOf<String>() }
    var customerName by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Welcome!") }
    val customerTimes = remember { mutableStateMapOf<String, String>() }

    //Challenge 3
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        //Challenge 4
        Text(
            text="Restaurant Waiting List",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(12.dp))

        //Challenge 5
        OutlinedTextField(
            value = customerName,
            label = { Text("Customer name") },
            onValueChange = {customerName = it},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (customerName.isNotBlank()){
                    val newCustomer = customerName
                    val currentTime = LocalTime.now()
                        .format(DateTimeFormatter.ofPattern("hh:mm a"))

                    waitingList.add(customerName)

                    customerTimes[newCustomer] = currentTime

                    message = "$customerName added to waiting list"
                    customerName = ""
                } else {
                    message = "Please enter a name"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Customer")
        }
        Spacer(modifier = Modifier.height(8.dp))

        //Challenge 6
        Button(
            onClick = {
                waitingList.addAll(vipCustomers)
                message = "VIP customers added"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load VIP Customers")
        }
        Spacer(modifier = Modifier.height(8.dp))

        //Challenge 7
        Button(
            onClick = {
                if (waitingList.isNotEmpty()){
                    val nextCustomer = waitingList.removeAt(0) //Queue
                    seatedHistory.add(nextCustomer) //Stack: Push
                    message = "$nextCustomer is now seated"
                } else {
                    message = "No customers in line"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Seat Next Customer")
        }

        //Challenge 1 Session 4
        Spacer(modifier = Modifier.height(16.dp))
        Text("Message: $message")
        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            //Challenge 2 Session 4
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Waiting List (Queue)")
                Spacer(modifier = Modifier.height(8.dp))

                //Challenge 3 Session 4
                if (waitingList.isNotEmpty()){
                    waitingList.forEachIndexed { index, customer ->
                            Text("${index + 1}. $customer")
                    }
                }
                else {
                    Text("No customers waiting")
                }
            }
        }
        //Challenge 4 Session 4
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Seated History (Stack)")
                Spacer(modifier = Modifier.height(8.dp))

                //Challenge 5 Session 4
                if(seatedHistory.isNotEmpty()){
                    seatedHistory.reversed().forEach { customer -> Text("- $customer") }
                }
                else{
                    Text("No customers seated yet")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Customer Arrival Times (HashMap)")
                Spacer(modifier = Modifier.height(8.dp))

                if(customerTimes.isEmpty()){
                    Text("No customer data yet")
                }
                else {
                    customerTimes.forEach { (customer, time) ->
                        Text("$customer - Arrived at: $time")
                    }
                }
            }
        }
    }

}

//Challenge 1
@Preview(showBackground = true)
@Composable
fun RestaurantScreenPreview() {
    MaterialTheme {
        RestaurantScreen()
    }
}