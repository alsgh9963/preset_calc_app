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
import org.json.JSONArray
import org.json.JSONObject

data class SettingsUiState(
    val types: List<PresetType>     = emptyList(),
    val selectedTypeId: Int?        = null,
    val buttons: List<PresetButton> = emptyList(),
    /** non-null 이면 QR 공유 다이얼로그 표시: Pair(타입명, JSON) */
    val qrShareData: Pair<String, String>? = null,
    /** QR 가져오기 결과 메시지 */
    val importMessage: String? = null
)

class SettingsViewModel(private val repo: PresetRepository) : ViewModel() {

    private val _state = MutableStateFlow(SettingsUiState())
    val state: StateFlow<SettingsUiState> = _state.asStateFlow()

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

    fun selectType(typeId: Int?) {
        _state.update { it.copy(selectedTypeId = typeId) }
        loadButtons(typeId)
    }

    private fun loadButtons(typeId: Int?) {
        buttonsJob?.cancel()
        if (typeId == null) {
            _state.update { it.copy(buttons = emptyList()) }
            return
        }
        buttonsJob = viewModelScope.launch {
            repo.getButtonsByType(typeId).collect { btns ->
                _state.update { it.copy(buttons = btns) }
            }
        }
    }

    fun addType(name: String) {
        if (name.isBlank()) return
        viewModelScope.launch { repo.addType(name.trim()) }
    }

    fun deleteType(type: PresetType) {
        viewModelScope.launch { repo.deleteType(type) }
    }

    fun addButton(label: String, value: String) {
        val typeId = _state.value.selectedTypeId ?: return
        if (label.isBlank()) return
        val v = value.toDoubleOrNull() ?: return
        viewModelScope.launch { repo.addButton(typeId, label.trim(), v) }
    }

    fun updateButton(button: PresetButton, newLabel: String, newValue: String) {
        val v = newValue.toDoubleOrNull() ?: return
        viewModelScope.launch { repo.updateButton(button.copy(label = newLabel.trim(), value = v)) }
    }

    fun deleteButton(button: PresetButton) {
        viewModelScope.launch { repo.deleteButton(button) }
    }

    // ─────────────────────── QR 공유 ────────────────────────

    /** 타입 + 버튼 목록을 JSON으로 변환해 QR 다이얼로그 표시 */
    fun prepareShareQr(typeId: Int) {
        viewModelScope.launch {
            val type = _state.value.types.find { it.id == typeId } ?: return@launch
            val buttons = repo.getButtonsByTypeOnce(typeId)
            val json = buildShareJson(type.name, buttons)
            _state.update { it.copy(qrShareData = Pair(type.name, json)) }
        }
    }

    fun dismissShareQr() {
        _state.update { it.copy(qrShareData = null) }
    }

    /** QR 스캔 결과 JSON을 파싱해 DB에 저장 */
    fun importFromQr(json: String) {
        viewModelScope.launch {
            try {
                val obj = JSONObject(json)
                val typeName = obj.getString("type")
                val buttonsArr = obj.getJSONArray("buttons")

                // 중복 이름이면 "(2)", "(3)" ... 붙이기
                var finalName = typeName
                val existingNames = _state.value.types.map { it.name }
                if (existingNames.contains(finalName)) {
                    var counter = 2
                    while (existingNames.contains("$finalName ($counter)")) counter++
                    finalName = "$finalName ($counter)"
                }

                val typeId = repo.addType(finalName).toInt()
                for (i in 0 until buttonsArr.length()) {
                    val btn = buttonsArr.getJSONObject(i)
                    repo.addButton(typeId, btn.getString("label"), btn.getDouble("value"))
                }
                _state.update { it.copy(importMessage = "'$finalName' 가져오기 완료!") }
            } catch (_: Exception) {
                _state.update { it.copy(importMessage = "올바른 QR 코드가 아닙니다") }
            }
        }
    }

    fun clearImportMessage() {
        _state.update { it.copy(importMessage = null) }
    }

    private fun buildShareJson(typeName: String, buttons: List<PresetButton>): String {
        val root = JSONObject()
        root.put("type", typeName)
        val arr = JSONArray()
        buttons.forEach { btn ->
            arr.put(JSONObject().apply {
                put("label", btn.label)
                put("value", btn.value)
            })
        }
        root.put("buttons", arr)
        return root.toString()
    }

    // ─────────────────────── 순서 변경 ───────────────────────

    /** direction: -1 = 위로, +1 = 아래로 */
    fun moveButton(button: PresetButton, direction: Int) {
        val buttons = _state.value.buttons.toMutableList()
        val idx = buttons.indexOfFirst { it.id == button.id }
        val newIdx = idx + direction
        if (idx < 0 || newIdx < 0 || newIdx >= buttons.size) return

        val tmp = buttons[idx]
        buttons[idx] = buttons[newIdx]
        buttons[newIdx] = tmp

        viewModelScope.launch {
            buttons.forEachIndexed { i, btn ->
                repo.updateButton(btn.copy(sortOrder = i))
            }
        }
    }

    class Factory(private val repo: PresetRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return SettingsViewModel(repo) as T
        }
    }
}
