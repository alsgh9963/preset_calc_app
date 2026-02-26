package com.presetcalc.app.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PresetTypeDao {
    @Query("SELECT * FROM preset_types ORDER BY sortOrder ASC, id ASC")
    fun getAll(): Flow<List<PresetType>>

    @Insert
    suspend fun insert(type: PresetType): Long

    @Delete
    suspend fun delete(type: PresetType)
}
