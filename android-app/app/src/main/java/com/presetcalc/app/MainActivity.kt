package com.presetcalc.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.presetcalc.app.data.repository.PresetRepository
import com.presetcalc.app.ui.screen.CalcScreen
import com.presetcalc.app.ui.screen.SettingsScreen
import com.presetcalc.app.ui.theme.*
import com.presetcalc.app.ui.viewmodel.CalcViewModel
import com.presetcalc.app.ui.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 상태바 / 네비게이션바 어둡게
        window.statusBarColor     = android.graphics.Color.parseColor("#0d0e12")
        window.navigationBarColor = android.graphics.Color.parseColor("#0d0e12")

        // Application 레벨 Singleton repo 사용 (Activity 재생성마다 중복 생성 방지)
        val repo = (application as App).repository

        setContent {
            PresetCalcTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color    = BgDark
                ) {
                    MainApp(repo)
                }
            }
        }
    }
}

// ───────────────────────────── MainApp ───────────────────────────────────

@Composable
private fun MainApp(repo: PresetRepository) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val calcFactory     = remember { CalcViewModel.Factory(repo) }
    val settingsFactory = remember { SettingsViewModel.Factory(repo) }
    val calcVm: CalcViewModel         = viewModel(factory = calcFactory)
    val settingsVm: SettingsViewModel = viewModel(factory = settingsFactory)

    Column(modifier = Modifier.fillMaxSize()) {
        TabBar(
            selectedTab  = selectedTab,
            onTabSelect  = { selectedTab = it },
            modifier     = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )

        when (selectedTab) {
            0 -> CalcScreen(
                viewModel = calcVm,
                modifier  = Modifier.weight(1f)
            )
            1 -> SettingsScreen(
                viewModel = settingsVm,
                modifier  = Modifier.weight(1f)
            )
        }
    }
}

// ───────────────────────────── TabBar ────────────────────────────────────

@Composable
private fun TabBar(
    selectedTab: Int,
    onTabSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(14.dp),
        color    = Surface2,
        border   = BorderStroke(1.5.dp, Border)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            TabItem(
                label      = "🧮 계산기",
                isSelected = selectedTab == 0,
                onClick    = { onTabSelect(0) },
                modifier   = Modifier.weight(1f)
            )
            TabItem(
                label      = "⚙️ 설정",
                isSelected = selectedTab == 1,
                onClick    = { onTabSelect(1) },
                modifier   = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun TabItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick  = onClick,
        modifier = modifier,
        shape    = RoundedCornerShape(10.dp),
        color    = if (isSelected) Blue else Color.Transparent
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier         = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
        ) {
            Text(
                text       = label,
                color      = if (isSelected) Color.White else TextSub,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                fontSize   = 15.sp,
                textAlign  = TextAlign.Center
            )
        }
    }
}
