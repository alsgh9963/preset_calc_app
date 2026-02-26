package com.presetcalc.app.ui.screen

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.presetcalc.app.data.db.PresetButton
import com.presetcalc.app.data.db.PresetType
import com.presetcalc.app.ui.theme.*
import com.presetcalc.app.ui.viewmodel.CalcUiState
import com.presetcalc.app.ui.viewmodel.CalcViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.DecimalFormat

// ───────────────────────────── 숫자 포매팅 ─────────────────────────────

private val intFmt  = DecimalFormat("#,###")
private val dblFmt  = DecimalFormat("#,###.##")

private fun Double.fmt(): String =
    if (this % 1.0 == 0.0) intFmt.format(this.toLong()) else dblFmt.format(this)

private fun String.fmtBuffer(): String =
    this.toLongOrNull()?.let { intFmt.format(it) } ?: this

// ───────────────────────────── 수식 AnnotatedString ─────────────────────

private fun buildFormula(state: CalcUiState): AnnotatedString = buildAnnotatedString {
    if (!state.isConfirmed) {
        withStyle(SpanStyle(color = TextSub)) { append("숫자를 입력하고 확정하세요") }
        return@buildAnnotatedString
    }
    val base = state.baseValue ?: 0.0
    withStyle(SpanStyle(color = TextMain)) { append(base.fmt()) }
    for (click in state.btnClicks) {
        if (click.value >= 0) {
            withStyle(SpanStyle(color = Green)) { append("  +  ${click.value.fmt()}") }
        } else {
            withStyle(SpanStyle(color = Red)) { append("  −  ${(-click.value).fmt()}") }
        }
    }
    if (state.btnClicks.isNotEmpty()) {
        withStyle(SpanStyle(color = TextSub)) { append("  =  ${state.currentValue.fmt()}") }
    }
}

// ───────────────────────────── CalcScreen ────────────────────────────────

@Composable
fun CalcScreen(viewModel: CalcViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {
        // 스크롤 가능한 상단 영역
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TypeDropdown(
                types        = state.types,
                selectedType = state.selectedType,
                onTypeSelect = viewModel::selectType
            )

            CalcDisplay(state = state)

            Text(
                text  = "프리셋 버튼",
                color = TextSub,
                fontSize = 13.sp,
                modifier = Modifier.padding(start = 2.dp)
            )

            when {
                state.types.isEmpty() ->
                    EmptyHint("설정에서 타입을 추가하세요")
                state.buttons.isEmpty() ->
                    EmptyHint("이 타입에 버튼이 없습니다")
                else -> PresetGrid(
                    buttons   = state.buttons,
                    isEnabled = state.isConfirmed,
                    onPresetClick = viewModel::clickPreset
                )
            }

            Spacer(Modifier.height(4.dp))
        }

        // 고정 하단 키패드
        NumericKeypad(
            modifier  = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            onDigit   = viewModel::inputNum,
            onBack    = viewModel::backspace,
            onConfirm = viewModel::confirmBase,
            onReset   = viewModel::resetAll
        )
    }
}

// ───────────────────────────── TypeDropdown ──────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TypeDropdown(
    types: List<PresetType>,
    selectedType: PresetType?,
    onTypeSelect: (PresetType) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (types.isNotEmpty()) expanded = it }
    ) {
        OutlinedTextField(
            value = selectedType?.name ?: if (types.isEmpty()) "설정에서 타입을 추가하세요" else "타입 선택",
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            trailingIcon = {
                if (types.isNotEmpty()) ExposedDropdownMenuDefaults.TrailingIcon(expanded)
            },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor    = Blue,
                unfocusedBorderColor  = Border,
                focusedTextColor      = TextMain,
                unfocusedTextColor    = if (selectedType == null) TextSub else TextMain,
                cursorColor           = Blue,
                focusedContainerColor   = Surface2,
                unfocusedContainerColor = Surface2,
                focusedTrailingIconColor   = TextSub,
                unfocusedTrailingIconColor = TextSub,
                focusedLabelColor   = TextSub,
                unfocusedLabelColor = TextSub
            )
        )

        ExposedDropdownMenu(
            expanded         = expanded,
            onDismissRequest = { expanded = false }
        ) {
            types.forEach { type ->
                DropdownMenuItem(
                    text = { Text(type.name, color = TextMain) },
                    onClick = {
                        onTypeSelect(type)
                        expanded = false
                    },
                    colors = MenuDefaults.itemColors(textColor = TextMain)
                )
            }
        }
    }
}

// ───────────────────────────── CalcDisplay ───────────────────────────────

@Composable
private fun CalcDisplay(state: CalcUiState, modifier: Modifier = Modifier) {
    val formula = buildFormula(state)

    val displayValue: String
    val displayColor: Color
    if (!state.isConfirmed) {
        displayValue = state.inputBuffer.fmtBuffer()
        displayColor = TextMain
    } else {
        val v = state.currentValue
        displayValue = v.fmt()
        displayColor = if (v < 0) Red else Green
    }

    // bump 애니메이션
    val scope = rememberCoroutineScope()
    var targetScale by remember { mutableFloatStateOf(1f) }
    val animScale by animateFloatAsState(
        targetValue  = targetScale,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "bump"
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(18.dp),
        color    = Surface1,
        border   = BorderStroke(1.5.dp, Border)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text      = formula,
                fontSize  = 13.sp,
                textAlign = TextAlign.End,
                modifier  = Modifier.fillMaxWidth(),
                maxLines  = 3,
                overflow  = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text       = displayValue,
                color      = displayColor,
                fontSize   = 42.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                textAlign  = TextAlign.End,
                maxLines   = 1,
                overflow   = TextOverflow.Ellipsis,
                modifier   = Modifier
                    .fillMaxWidth()
                    .graphicsLayer(scaleX = animScale, scaleY = animScale)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication        = null
                    ) {
                        scope.launch {
                            targetScale = 1.08f
                            delay(60)
                            targetScale = 1f
                        }
                    }
            )
        }
    }
}

// ───────────────────────────── PresetGrid ────────────────────────────────

@Composable
private fun PresetGrid(
    buttons: List<PresetButton>,
    isEnabled: Boolean,
    onPresetClick: (PresetButton) -> Unit
) {
    val cols = 3
    val rows = (buttons.size + cols - 1) / cols

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(rows) { row ->
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(cols) { col ->
                    val idx = row * cols + col
                    if (idx < buttons.size) {
                        val btn = buttons[idx]
                        PresetBtn(
                            button    = btn,
                            isEnabled = isEnabled,
                            onClick   = { onPresetClick(btn) },
                            modifier  = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun PresetBtn(
    button: PresetButton,
    isEnabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interSrc = remember { MutableInteractionSource() }
    val pressed  by interSrc.collectIsPressedAsState()
    val scale    by animateFloatAsState(
        targetValue   = if (pressed && isEnabled) 0.95f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label         = "presetScale"
    )

    Surface(
        onClick   = onClick,
        enabled   = isEnabled,
        modifier  = modifier
            .height(70.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .alpha(if (isEnabled) 1f else 0.35f),
        shape     = RoundedCornerShape(14.dp),
        color     = Surface2,
        border    = BorderStroke(1.5.dp, Border),
        interactionSource = interSrc
    ) {
        Column(
            modifier            = Modifier
                .fillMaxSize()
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text       = button.label,
                color      = TextMain,
                fontWeight = FontWeight.Bold,
                fontSize   = 13.sp,
                maxLines   = 1,
                overflow   = TextOverflow.Ellipsis
            )
            val valColor = if (button.value >= 0) Green else Red
            val valText  = if (button.value >= 0) "+${button.value.fmt()}" else button.value.fmt()
            Text(
                text       = valText,
                color      = valColor,
                fontSize   = 11.sp,
                fontFamily = FontFamily.Monospace,
                maxLines   = 1
            )
        }
    }
}

// ───────────────────────────── NumericKeypad ─────────────────────────────

@Composable
fun NumericKeypad(
    onDigit: (String) -> Unit,
    onBack: () -> Unit,
    onConfirm: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    val gap      = 8.dp
    val rowH     = 56.dp

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(gap)) {
        // Row 1 : 7 8 9 리셋
        Row(
            modifier              = Modifier.fillMaxWidth().height(rowH),
            horizontalArrangement = Arrangement.spacedBy(gap)
        ) {
            listOf("7", "8", "9").forEach { n ->
                KbdBtn(Modifier.weight(1f).fillMaxHeight(), onClick = { onDigit(n) }) {
                    Text(n, color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Medium)
                }
            }
            KbdBtn(
                modifier  = Modifier.weight(1f).fillMaxHeight(),
                bg        = RedLight,
                border    = Red,
                onClick   = onReset
            ) {
                Text("리셋", color = Red, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Row 2 : 4 5 6 ←
        Row(
            modifier              = Modifier.fillMaxWidth().height(rowH),
            horizontalArrangement = Arrangement.spacedBy(gap)
        ) {
            listOf("4", "5", "6").forEach { n ->
                KbdBtn(Modifier.weight(1f).fillMaxHeight(), onClick = { onDigit(n) }) {
                    Text(n, color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Medium)
                }
            }
            KbdBtn(Modifier.weight(1f).fillMaxHeight(), bg = Surface3, onClick = onBack) {
                Text("⌫", color = TextMain, fontSize = 22.sp)
            }
        }

        // Row 3+4 : [1 2 3 | 확정] / [0 | 확정]
        Row(
            modifier              = Modifier.fillMaxWidth().height(rowH * 2 + gap),
            horizontalArrangement = Arrangement.spacedBy(gap)
        ) {
            Column(
                modifier            = Modifier.weight(3f),
                verticalArrangement = Arrangement.spacedBy(gap)
            ) {
                Row(
                    modifier              = Modifier.fillMaxWidth().weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(gap)
                ) {
                    listOf("1", "2", "3").forEach { n ->
                        KbdBtn(Modifier.weight(1f).fillMaxHeight(), onClick = { onDigit(n) }) {
                            Text(n, color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
                Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
                    KbdBtn(Modifier.fillMaxSize(), onClick = { onDigit("0") }) {
                        Text("0", color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
            // 확정 버튼 (2행 차지)
            KbdBtn(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                bg       = Blue,
                onClick  = onConfirm
            ) {
                Text(
                    text       = "확정",
                    color      = Color.White,
                    fontSize   = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun KbdBtn(
    modifier : Modifier = Modifier,
    bg       : Color    = Surface2,
    border   : Color    = Border,
    onClick  : () -> Unit,
    content  : @Composable ColumnScope.() -> Unit
) {
    val interSrc = remember { MutableInteractionSource() }
    val pressed  by interSrc.collectIsPressedAsState()
    val scale    by animateFloatAsState(
        targetValue   = if (pressed) 0.95f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label         = "kbdScale"
    )
    val activeBg = when {
        bg == RedLight && pressed -> Red
        pressed                   -> bg.copy(alpha = (bg.alpha * 0.7f).coerceAtMost(1f))
        else                      -> bg
    }

    Surface(
        onClick           = onClick,
        modifier          = modifier.graphicsLayer(scaleX = scale, scaleY = scale),
        shape             = RoundedCornerShape(14.dp),
        color             = activeBg,
        border            = BorderStroke(1.5.dp, border),
        interactionSource = interSrc
    ) {
        Column(
            modifier            = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            content             = content
        )
    }
}

@Composable
private fun EmptyHint(text: String) {
    Box(
        modifier            = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        contentAlignment    = Alignment.Center
    ) {
        Text(text, color = TextSub, fontSize = 14.sp)
    }
}
