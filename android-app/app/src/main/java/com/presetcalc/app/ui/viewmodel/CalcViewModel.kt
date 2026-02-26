package com.presetcalc.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.presetcalc.app.data.db.PresetButton
import com.presetcalc.app.data.db.PresetType
import com.presetcalc.app.data.repository.PresetRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class BtnClick(val label: String, val value: Double)

data class CalcUiState(
    val types: List<PresetType>   = emptyList(),
    val selectedTypeId: Int?      = null,
    val buttons: List<PresetButton> = emptyList(),
    val inputBuffer: String       = "0",
    val baseValue: Double?        = null,
    val isConfirmed: Boolean      = false,
    val btnClicks: List<BtnClick> = emptyList()
) {
    // 소수점 2자리까지 정확하게 합산 (부동소수점 누적 오차 제거)
    val currentValue: Double
        get() {
            val sum = (baseValue ?: 0.0) + btnClicks.sumOf { it.value }
            return Math.round(sum * 100.0) / 100.0
        }

    val selectedType: PresetType?
        get() = types.find { it.id == selectedTypeId }
}

class CalcViewModel(private val repo: PresetRepository) : ViewModel() {

    private val _state = MutableStateFlow(CalcUiState())
    val state: StateFlow<CalcUiState> = _state.asStateFlow()

    private var buttonsJob: Job? = null

    init {
        viewModelScope.launch {
            repo.getAllTypes().collect { types ->
                val cur = _state.value
                val selId = if (types.any { it.id == cur.selectedTypeId }) {
                    cur.selectedTypeId
                } else {
                    types.firstOrNull()?.id
                }
                _state.update { it.copy(types = types, selectedTypeId = selId) }
                if (selId != cur.selectedTypeId) loadButtons(selId)
            }
        }
    }

    fun selectType(type: PresetType) {
        _state.update { it.copy(selectedTypeId = type.id) }
        loadButtons(type.id)
        resetAll()
    }

    private fun loadButtons(typeId: Int?) {
        buttonsJob?.cancel()
        if (typeId == null) {
            _state.update { it.copy(buttons = emptyList()) }
            return
        }
        buttonsJob = viewModelScope.launch {
            repo.getButtonsByType(typeId).collect { buttons ->
                _state.update { it.copy(buttons = buttons) }
            }
        }
    }

    fun inputNum(n: String) {
        _state.update { state ->
            if (state.isConfirmed) {
                state.copy(
                    inputBuffer = n,
                    isConfirmed = false,
                    baseValue   = null,
                    btnClicks   = emptyList()
                )
            } else {
                val buf = if (state.inputBuffer == "0") n else state.inputBuffer + n
                state.copy(inputBuffer = buf)
            }
        }
    }

    fun backspace() {
        _state.update { state ->
            if (state.isConfirmed) return@update state
            val buf = if (state.inputBuffer.length <= 1) "0" else state.inputBuffer.dropLast(1)
            state.copy(inputBuffer = buf)
        }
    }

    fun confirmBase() {
        _state.update { state ->
            val value = state.inputBuffer.toDoubleOrNull() ?: 0.0
            state.copy(
                baseValue   = value,
                isConfirmed = true,
                btnClicks   = emptyList()
            )
        }
    }

    fun resetAll() {
        _state.update {
            it.copy(
                inputBuffer = "0",
                baseValue   = null,
                isConfirmed = false,
                btnClicks   = emptyList()
            )
        }
    }

    fun clickPreset(button: PresetButton) {
        _state.update { state ->
            if (!state.isConfirmed) return@update state
            // 최대 200회까지만 누적 (메모리 보호)
            if (state.btnClicks.size >= 200) return@update state
            state.copy(btnClicks = state.btnClicks + BtnClick(button.label, button.value))
        }
    }

    class Factory(private val repo: PresetRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return CalcViewModel(repo) as T
        }
    }
}
