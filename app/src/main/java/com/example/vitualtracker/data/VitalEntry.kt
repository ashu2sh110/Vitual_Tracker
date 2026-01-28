package com.example.vitalstracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vitals_table")
data class VitalEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val systolic: String,
    val diastolic: String,
    val heartRate: String,
    val weight: String,
    val babyKicks: String,
    val timestamp: Long = System.currentTimeMillis()
)