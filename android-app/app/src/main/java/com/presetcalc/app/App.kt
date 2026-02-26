package com.presetcalc.app

import android.app.Application
import com.presetcalc.app.data.db.AppDatabase
import com.presetcalc.app.data.repository.PresetRepository

/**
 * 앱 수명 동안 Repository를 하나만 유지.
 * Activity 재생성(화면 회전 등)마다 중복 생성되는 문제 방지.
 */
class App : Application() {

    val repository: PresetRepository by lazy {
        val db = AppDatabase.getInstance(this)
        PresetRepository(db.presetTypeDao(), db.presetButtonDao())
    }
}
