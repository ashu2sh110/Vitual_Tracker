package com.example.vitalstracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vitalstracker.data.VitalEntry
import com.example.vitalstracker.viewmodel.VitalsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VitalsScreen(viewModel: VitalsViewModel = viewModel()) {
    val vitals by viewModel.vitalsList.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Pregnancy Vitals Tracker") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Vitals")
            }
        }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(vitals) { vital ->
                VitalCard(vital)
            }
        }

        if (showDialog) {
            AddVitalDialog(
                onDismiss = { showDialog = false },
                onConfirm = { sys, dia, heart, weight, kicks ->
                    viewModel.addVital(sys, dia, heart, weight, kicks)
                    showDialog = false
                }
            )
        }
    }
}

@Composable
fun VitalCard(vital: VitalEntry) {
    Card(elevation = CardDefaults.cardElevation(4.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "BP: ${vital.systolic}/${vital.diastolic} mmHg", style = MaterialTheme.typography.titleMedium)
            Text(text = "Heart Rate: ${vital.heartRate} bpm")
            Text(text = "Weight: ${vital.weight} kg")
            Text(text = "Baby Kicks: ${vital.babyKicks}")
        }
    }
}

@Composable
fun AddVitalDialog(onDismiss: () -> Unit, onConfirm: (String, String, String, String, String) -> Unit) {
    var sys by remember { mutableStateOf("") }
    var dia by remember { mutableStateOf("") }
    var heart by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var kicks by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Log Vitals") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = sys, onValueChange = { sys = it }, label = { Text("Sys BP") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = dia, onValueChange = { dia = it }, label = { Text("Dia BP") }, modifier = Modifier.weight(1f))
                }
                OutlinedTextField(value = heart, onValueChange = { heart = it }, label = { Text("Heart Rate") })
                OutlinedTextField(value = weight, onValueChange = { weight = it }, label = { Text("Weight (kg)") })
                OutlinedTextField(value = kicks, onValueChange = { kicks = it }, label = { Text("Baby Kicks") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(sys, dia, heart, weight, kicks) }) {
                Text("Submit")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}