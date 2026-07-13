package com.osf.farmers.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.osf.farmers.data.local.dao.FarmerDao
import com.osf.farmers.data.local.entity.FarmerEntity

@Database(
    entities = [FarmerEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FarmersDatabase : RoomDatabase() {

    abstract fun farmerDao(): FarmerDao
}