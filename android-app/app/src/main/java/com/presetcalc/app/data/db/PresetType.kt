package com.presetcalc.app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "preset_types")
data class PresetType(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val sortOrder: Int = 0
)
