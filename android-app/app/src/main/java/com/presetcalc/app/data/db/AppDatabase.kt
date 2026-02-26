package com.presetcalc.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [PresetType::class, PresetButton::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun presetTypeDao(): PresetTypeDao
    abstract fun presetButtonDao(): PresetButtonDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "preset_calc_db"
                )
                    // DB 스키마 버전 업 시 마이그레이션 경로가 없으면 안전하게 재생성
                    // (사용자 데이터가 초기화되므로 실서비스 전에 Migration 작성 필요)
                    .fallbackToDestructiveMigration()
                    // WAL 모드: 읽기·쓰기 동시 처리 성능 향상, 앱 종료 시 자동 체크포인트
                    .setJournalMode(RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
