package com.presetcalc.app.data.repository

import com.presetcalc.app.data.db.*
import kotlinx.coroutines.flow.Flow

class PresetRepository(
    private val typeDao: PresetTypeDao,
    private val buttonDao: PresetButtonDao
) {
    fun getAllTypes(): Flow<List<PresetType>> = typeDao.getAll()

    suspend fun addType(name: String) = typeDao.insert(PresetType(name = name))

    suspend fun deleteType(type: PresetType) = typeDao.delete(type)

    fun getButtonsByType(typeId: Int): Flow<List<PresetButton>> = buttonDao.getByTypeId(typeId)

    suspend fun getButtonsByTypeOnce(typeId: Int): List<PresetButton> = buttonDao.getByTypeIdOnce(typeId)

    suspend fun addButton(typeId: Int, label: String, value: Double) =
        buttonDao.insert(PresetButton(typeId = typeId, label = label, value = value))

    suspend fun updateButton(button: PresetButton) = buttonDao.update(button)

    suspend fun deleteButton(button: PresetButton) = buttonDao.delete(button)
}
