package com.example.vitalstracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vitalstracker.data.VitalEntry
import com.example.vitalstracker.data.VitalsDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VitalsViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = VitalsDatabase.getDatabase(application).vitalsDao()

    val vitalsList: StateFlow<List<VitalEntry>> = dao.getAllVitals()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addVital(sys: String, dia: String, heart: String, weight: String, kicks: String) {
        viewModelScope.launch {
            val entry = VitalEntry(
                systolic = sys, diastolic = dia, heartRate = heart,
                weight = weight, babyKicks = kicks
            )
            dao.insertVital(entry)
        }
    }
}