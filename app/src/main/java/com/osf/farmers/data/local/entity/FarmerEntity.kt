package com.osf.farmers.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farmers")
data class FarmerEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val mobileNumber: String,
    val language: String,
    val village: String,
    val district: String,
    val landArea: Double,
    val soilType: String,

    // Farm Details
    val cropName: String,
    val acreage: Double,
    val sowingDate: String,
    val waterSource: String,

    // Tractor
    val tractorBooking: Boolean = false,

    // Budget
    val seedCost: Double = 0.0,
    val fertilizerCost: Double = 0.0,
    val laborCost: Double = 0.0,
    val machineryCost: Double = 0.0,
    val irrigationCost: Double = 0.0,
    val miscellaneousCost: Double = 0.0,
    val totalBudget: Double = 0.0
)