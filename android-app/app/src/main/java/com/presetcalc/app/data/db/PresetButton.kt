package com.presetcalc.app.data.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "preset_buttons",
    foreignKeys = [
        ForeignKey(
            entity = PresetType::class,
            parentColumns = ["id"],
            childColumns = ["typeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["typeId"])]
)
data class PresetButton(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val typeId: Int,
    val label: String,
    val value: Double,
    val sortOrder: Int = 0
)
