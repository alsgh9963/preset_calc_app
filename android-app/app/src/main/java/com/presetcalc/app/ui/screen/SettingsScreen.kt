package com.presetcalc.app.ui.screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import com.presetcalc.app.data.db.PresetButton
import com.presetcalc.app.data.db.PresetType
import com.presetcalc.app.ui.theme.*
import com.presetcalc.app.ui.viewmodel.SettingsViewModel
import java.text.DecimalFormat

private val sFmt = DecimalFormat("#,###.##")
private fun Double.sFmt(): String = if (this % 1.0 == 0.0) this.toLong().toString() else sFmt.format(this)

// ───────────────────────────── SettingsScreen ────────────────────────────

@Composable
fun SettingsScreen(viewModel: SettingsViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    // QR 스캔 런처
    val scanLauncher = rememberLauncherForActivityResult(ScanContract()) { result ->
        result.contents?.let { json -> viewModel.importFromQr(json) }
    }

    // QR 공유 다이얼로그
    state.qrShareData?.let { (typeName, json) ->
        QrCodeDialog(
            typeName  = typeName,
            jsonText  = json,
            onDismiss = viewModel::dismissShareQr
        )
    }

    // 가져오기 결과 스낵바
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(state.importMessage) {
        state.importMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearImportMessage()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TypeManagementCard(
                types       = state.types,
                onAdd       = viewModel::addType,
                onDelete    = viewModel::deleteType,
                onShareQr   = { viewModel.prepareShareQr(it) },
                onScanQr    = {
                    scanLauncher.launch(ScanOptions().apply {
                        setDesiredBarcodeFormats(ScanOptions.QR_CODE)
                        setPrompt("프리셋 QR 코드를 스캔하세요")
                        setBeepEnabled(false)
                        setOrientationLocked(false)
                    })
                }
            )

            ButtonManagementCard(
                types          = state.types,
                selectedTypeId = state.selectedTypeId,
                buttons        = state.buttons,
                onTypeSelect   = { viewModel.selectType(it) },
                onAddButton    = viewModel::addButton,
                onUpdateButton = viewModel::updateButton,
                onDeleteButton = viewModel::deleteButton,
                onMoveButton   = viewModel::moveButton
            )

            Spacer(Modifier.height(20.dp))
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier  = Modifier.align(Alignment.BottomCenter)
        ) { data ->
            Snackbar(
                snackbarData    = data,
                containerColor  = Surface3,
                contentColor    = TextMain
            )
        }
    }
}

// ───────────────────────────── TypeManagementCard ────────────────────────

@Composable
private fun TypeManagementCard(
    types: List<PresetType>,
    onAdd: (String) -> Unit,
    onDelete: (PresetType) -> Unit,
    onShareQr: (Int) -> Unit,
    onScanQr: () -> Unit
) {
    var input by remember { mutableStateOf("") }
    var deleteTarget by remember { mutableStateOf<PresetType?>(null) }

    SettingsCard(
        title = "📂 타입 관리",
        badge = types.size
    ) {
        // 입력 행
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment     = Alignment.CenterVertically
        ) {
            DarkTextField(
                value         = input,
                onValueChange = { input = it },
                placeholder   = "타입 이름",
                modifier      = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    if (input.isNotBlank()) {
                        onAdd(input)
                        input = ""
                    }
                },
                shape  = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Blue)
            ) {
                Text("추가", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        if (types.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            // 타입 태그 목록
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                types.forEach { type ->
                    TypeTag(
                        type      = type,
                        onShareQr = { onShareQr(type.id) },
                        onDelete  = { deleteTarget = type }
                    )
                }
            }
        }

        // QR 가져오기 버튼
        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick  = onScanQr,
            modifier = Modifier.fillMaxWidth(),
            shape    = RoundedCornerShape(10.dp),
            border   = BorderStroke(1.5.dp, Blue),
            colors   = ButtonDefaults.outlinedButtonColors(contentColor = Blue)
        ) {
            Text("📷  QR로 가져오기", fontWeight = FontWeight.Bold)
        }
    }

    deleteTarget?.let { t ->
        ConfirmDialog(
            message   = "'${t.name}' 타입과 모든 버튼을 삭제합니다.",
            onConfirm = { onDelete(t); deleteTarget = null },
            onDismiss = { deleteTarget = null }
        )
    }
}

@Composable
private fun TypeTag(
    type: PresetType,
    onShareQr: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        shape  = RoundedCornerShape(10.dp),
        color  = Surface3,
        border = BorderStroke(1.dp, Border)
    ) {
        Row(
            modifier          = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text       = type.name,
                color      = TextMain,
                fontWeight = FontWeight.Medium,
                fontSize   = 15.sp,
                modifier   = Modifier.weight(1f),
                maxLines   = 1,
                overflow   = TextOverflow.Ellipsis
            )
            // QR 공유 버튼
            TextButton(
                onClick        = onShareQr,
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text("QR", color = Blue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            // 삭제 버튼
            TextButton(
                onClick        = onDelete,
                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text("✕", color = Red, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ───────────────────────────── ButtonManagementCard ──────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ButtonManagementCard(
    types: List<PresetType>,
    selectedTypeId: Int?,
    buttons: List<PresetButton>,
    onTypeSelect: (Int?) -> Unit,
    onAddButton: (String, String) -> Unit,
    onUpdateButton: (PresetButton, String, String) -> Unit,
    onDeleteButton: (PresetButton) -> Unit,
    onMoveButton: (PresetButton, Int) -> Unit
) {
    var labelInput by remember { mutableStateOf("") }
    var valueInput by remember { mutableStateOf("") }
    var deleteTarget by remember { mutableStateOf<PresetButton?>(null) }
    var editingId by remember { mutableStateOf<Int?>(null) }
    var editLabel by remember { mutableStateOf("") }
    var editValue by remember { mutableStateOf("") }
    var ddExpanded by remember { mutableStateOf(false) }

    val selectedType = types.find { it.id == selectedTypeId }

    SettingsCard(title = "🎛️ 버튼 관리") {
        // 타입 드롭다운
        if (types.isNotEmpty()) {
            ExposedDropdownMenuBox(
                expanded         = ddExpanded,
                onExpandedChange = { ddExpanded = it }
            ) {
                OutlinedTextField(
                    value         = selectedType?.name ?: "타입 선택",
                    onValueChange = {},
                    readOnly      = true,
                    singleLine    = true,
                    trailingIcon  = { ExposedDropdownMenuDefaults.TrailingIcon(ddExpanded) },
                    modifier      = Modifier.menuAnchor().fillMaxWidth(),
                    shape         = RoundedCornerShape(10.dp),
                    colors        = settingsTextFieldColors()
                )
                ExposedDropdownMenu(
                    expanded         = ddExpanded,
                    onDismissRequest = { ddExpanded = false }
                ) {
                    types.forEach { t ->
                        DropdownMenuItem(
                            text    = { Text(t.name, color = TextMain) },
                            onClick = { onTypeSelect(t.id); ddExpanded = false },
                            colors  = MenuDefaults.itemColors(textColor = TextMain)
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
        }

        // 버튼 추가 폼
        if (selectedTypeId != null) {
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DarkTextField(
                    value         = labelInput,
                    onValueChange = { labelInput = it },
                    placeholder   = "버튼 이름",
                    modifier      = Modifier.weight(1f)
                )
                DarkTextField(
                    value         = valueInput,
                    onValueChange = { valueInput = it },
                    placeholder   = "값 (예: 500, -100)",
                    modifier      = Modifier.weight(1f),
                    keyboardType  = KeyboardType.Number
                )
            }

            Spacer(Modifier.height(6.dp))

            Button(
                onClick = {
                    onAddButton(labelInput, valueInput)
                    labelInput = ""; valueInput = ""
                },
                modifier = Modifier.fillMaxWidth(),
                shape    = RoundedCornerShape(10.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Blue)
            ) {
                Text("＋ 버튼 추가", color = Color.White, fontWeight = FontWeight.Bold)
            }

            Text(
                "※ 양수(+) / 음수(-) 모두 가능합니다",
                color    = TextSub,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )

            // 버튼 목록
            if (buttons.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = Border)
                Spacer(Modifier.height(8.dp))

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    buttons.forEachIndexed { idx, btn ->
                        if (editingId == btn.id) {
                            BtnEditRow(
                                label         = editLabel,
                                value         = editValue,
                                onLabelChange = { editLabel = it },
                                onValueChange = { editValue = it },
                                onSave = {
                                    onUpdateButton(btn, editLabel, editValue)
                                    editingId = null
                                },
                                onCancel = { editingId = null }
                            )
                        } else {
                            BtnRow(
                                btn        = btn,
                                isFirst    = idx == 0,
                                isLast     = idx == buttons.lastIndex,
                                onMoveUp   = { onMoveButton(btn, -1) },
                                onMoveDown = { onMoveButton(btn, +1) },
                                onEdit     = {
                                    editingId = btn.id
                                    editLabel = btn.label
                                    editValue = btn.value.sFmt()
                                },
                                onDelete   = { deleteTarget = btn }
                            )
                        }
                    }
                }
            }
        } else if (types.isEmpty()) {
            Text("먼저 타입을 추가해주세요", color = TextSub, fontSize = 14.sp)
        }
    }

    deleteTarget?.let { btn ->
        ConfirmDialog(
            message   = "'${btn.label}' 버튼을 삭제합니다.",
            onConfirm = { onDeleteButton(btn); deleteTarget = null },
            onDismiss = { deleteTarget = null }
        )
    }
}

@Composable
private fun BtnRow(
    btn: PresetButton,
    isFirst: Boolean,
    isLast: Boolean,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val valColor = if (btn.value >= 0) Green else Red
    val valText  = if (btn.value >= 0) "+${btn.value.sFmt()}" else btn.value.sFmt()

    Row(
        modifier          = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // ▲▼ 순서 변경 버튼
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            IconTextButton(
                text    = "▲",
                enabled = !isFirst,
                onClick = onMoveUp
            )
            IconTextButton(
                text    = "▼",
                enabled = !isLast,
                onClick = onMoveDown
            )
        }

        // 이름
        Text(
            btn.label,
            color      = TextMain,
            fontWeight = FontWeight.Bold,
            fontSize   = 14.sp,
            modifier   = Modifier
                .weight(1f)
                .padding(start = 6.dp),
            maxLines   = 1,
            overflow   = TextOverflow.Ellipsis
        )
        // 값
        Text(
            valText,
            color      = valColor,
            fontFamily = FontFamily.Monospace,
            fontSize   = 13.sp,
            modifier   = Modifier.padding(end = 4.dp)
        )
        TextButton(
            onClick        = onEdit,
            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp)
        ) {
            Text("수정", color = Blue, fontSize = 13.sp)
        }
        TextButton(
            onClick        = onDelete,
            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp)
        ) {
            Text("삭제", color = Red, fontSize = 13.sp)
        }
    }
}

@Composable
private fun IconTextButton(text: String, enabled: Boolean, onClick: () -> Unit) {
    TextButton(
        onClick        = onClick,
        enabled        = enabled,
        contentPadding = PaddingValues(0.dp),
        modifier       = Modifier.size(24.dp)
    ) {
        Text(
            text     = text,
            fontSize = 11.sp,
            color    = if (enabled) TextSub else Border
        )
    }
}

@Composable
private fun BtnEditRow(
    label: String,
    value: String,
    onLabelChange: (String) -> Unit,
    onValueChange: (String) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Surface3, RoundedCornerShape(10.dp))
            .border(BorderStroke(1.dp, Border), RoundedCornerShape(10.dp))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DarkTextField(
                value         = label,
                onValueChange = onLabelChange,
                placeholder   = "버튼 이름",
                modifier      = Modifier.weight(1f)
            )
            DarkTextField(
                value         = value,
                onValueChange = onValueChange,
                placeholder   = "값",
                modifier      = Modifier.weight(1f),
                keyboardType  = KeyboardType.Number
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick  = onSave,
                modifier = Modifier.weight(1f),
                shape    = RoundedCornerShape(8.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Blue)
            ) {
                Text("저장", color = Color.White)
            }
            OutlinedButton(
                onClick  = onCancel,
                modifier = Modifier.weight(1f),
                shape    = RoundedCornerShape(8.dp),
                border   = BorderStroke(1.dp, Border),
                colors   = ButtonDefaults.outlinedButtonColors(contentColor = TextSub)
            ) {
                Text("취소")
            }
        }
    }
}

// ───────────────────────────── 공통 컴포넌트 ─────────────────────────────

@Composable
private fun SettingsCard(
    title: String,
    badge: Int? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(18.dp),
        color    = Surface1,
        border   = BorderStroke(1.5.dp, Border)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier          = Modifier.padding(bottom = 14.dp)
            ) {
                Text(
                    text       = title,
                    color      = TextMain,
                    fontWeight = FontWeight.Bold,
                    fontSize   = 16.sp,
                    modifier   = Modifier.weight(1f)
                )
                badge?.let {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = BlueLight
                    ) {
                        Text(
                            text     = it.toString(),
                            color    = Blue,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }
            content()
        }
    }
}

@Composable
private fun DarkTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value         = value,
        onValueChange = onValueChange,
        placeholder   = { Text(placeholder, color = TextSub, fontSize = 13.sp) },
        singleLine    = true,
        modifier      = modifier,
        shape         = RoundedCornerShape(10.dp),
        textStyle     = androidx.compose.ui.text.TextStyle(color = TextMain, fontSize = 14.sp),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors        = settingsTextFieldColors()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun settingsTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor    = Blue,
    unfocusedBorderColor  = Border,
    focusedTextColor      = TextMain,
    unfocusedTextColor    = TextMain,
    cursorColor           = Blue,
    focusedContainerColor   = Surface2,
    unfocusedContainerColor = Surface2,
    focusedTrailingIconColor   = TextSub,
    unfocusedTrailingIconColor = TextSub
)

@Composable
private fun ConfirmDialog(
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title       = { Text("삭제 확인", color = TextMain, fontWeight = FontWeight.Bold) },
        text        = { Text(message, color = TextSub) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("삭제", color = Red, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("취소", color = TextSub)
            }
        },
        containerColor = Surface2,
        titleContentColor = TextMain,
        textContentColor  = TextSub
    )
}
