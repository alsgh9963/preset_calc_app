package com.presetcalc.app.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PresetButtonDao {
    @Query("SELECT * FROM preset_buttons WHERE typeId = :typeId ORDER BY sortOrder ASC, id ASC")
    fun getByTypeId(typeId: Int): Flow<List<PresetButton>>

    /** QR 공유용 일회성 조회 (Flow 아님) */
    @Query("SELECT * FROM preset_buttons WHERE typeId = :typeId ORDER BY sortOrder ASC, id ASC")
    suspend fun getByTypeIdOnce(typeId: Int): List<PresetButton>

    @Insert
    suspend fun insert(button: PresetButton): Long

    @Update
    suspend fun update(button: PresetButton)

    @Delete
    suspend fun delete(button: PresetButton)
}
