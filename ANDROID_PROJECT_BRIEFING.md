# 프리셋 계산기 Android 앱 전환 프로젝트 브리핑

> 새 대화창에서 이 파일을 먼저 읽고 작업을 이어가세요.
> 작성일: 2026-02-24

---

## 1. 프로젝트 목표

**기존 GAS(Google Apps Script) 웹앱을 완전한 네이티브 Android 앱으로 전환**

- 기존: Google Drive 스프레드시트를 DB로 사용 (비용/속도 문제)
- 목표: **사용자 기기 내부 저장소(SQLite/Room DB)** 로 전환 → 완전 무료, 오프라인 동작
- UI/UX: 기존 웹앱과 **완전히 동일한** 디자인·기능 유지
- 언어: **Kotlin + Jetpack Compose** (최신 안드로이드 스택)

---

## 2. 기존 웹앱 기능 명세 (반드시 그대로 구현할 것)

### 2-1. 전체 구조
- **탭 2개**: 🧮 계산기 탭 / ⚙️ 설정 탭
- 상단 탭 스위처 (파란 배경 활성탭, 둥근 모서리)

### 2-2. 계산기 탭 기능

#### 타입 선택 드롭다운 (슬림형)
- 설정에서 추가한 타입 목록을 드롭다운으로 선택
- 타입 변경 시 해당 타입의 프리셋 버튼 목록으로 교체
- 타입 없으면 "설정에서 타입을 추가하세요" 메시지

#### 계산기 디스플레이
- 상단: 수식 표시줄 (회색 작은 글씨)
  - 초기: "숫자를 입력하고 확정하세요"
  - 확정 후: "10,000" (기본값만)
  - 프리셋 클릭 후: "10,000 + 500 − 100 = 10,400" 형태
  - 기본값은 흰색, 더하기는 초록, 빼기는 빨강, = 결과는 회색
- 하단: 현재 값 (큰 숫자, 오른쪽 정렬)
  - 미확정: 흰색
  - 확정됨: 초록색
  - 음수: 빨강색
  - 클릭 시 살짝 커졌다 돌아오는 bump 애니메이션

#### 프리셋 버튼 그리드 (3열)
- "프리셋 버튼" 라벨
- 3열 그리드로 버튼 표시
- 각 버튼: 버튼이름(위, 굵게) + 값(아래, 모노폰트)
  - 양수값: 초록 (+1,000)
  - 음수값: 빨강 (-100)
- **확정 전에는 모든 프리셋 버튼 비활성(opacity 0.35)**
- 확정 후 활성화
- 클릭 시: btnClicks 배열에 {label, value} 추가 → updateResult() 호출
- 터치: 스크롤 중 잘못 눌리지 않도록 10px 이동 감지 후 무시

#### 숫자 키패드 (4열)
```
[7] [8] [9] [리셋]     ← 리셋: 빨간 배경/테두리
[4] [5] [6] [←]       ← ←: 백스페이스
[1] [2] [3] [확정]     ← 확정: 파란 배경, 2행 span
[   0   (3칸span)  ]
```
- 숫자 버튼: 어두운 배경
- 리셋: 빨간 반투명 배경 + 빨간 테두리 + 빨간 글씨 / 누르면 완전 빨강
- ← (백스페이스): 어두운 회색 배경
- 확정: 파란 배경, 오른쪽 세로로 2행 차지
- 0: 가로 3칸 차지

#### 계산기 로직
```
inputBuffer = '0'    // 키패드 입력 버퍼 (문자열)
baseValue   = null   // 확정된 기본값 (숫자)
isConfirmed = false  // 확정 여부
btnClicks   = []     // [{label, value}, ...] 클릭 이력

inputNum(n): isConfirmed면 새로 시작, 아니면 버퍼에 추가
backspace(): 버퍼 마지막 글자 제거
confirmBase(): inputBuffer → baseValue, isConfirmed=true
resetAll(): 모든 상태 초기화 (btnClicks, inputBuffer, baseValue, isConfirmed)
clickPreset(value, label): btnClicks에 추가, updateResult()
updateResult(): baseValue + Σ(btnClicks.value) 계산, 수식 + 결과 표시
```

### 2-3. 설정 탭 기능

#### 타입 관리 카드
- 제목: "📂 타입 관리" + 개수 뱃지
- 입력창 + "추가" 버튼 한 줄
- 타입 목록: 태그 형태 (이름 + ✕ 삭제 버튼)
- 삭제 시 confirm 다이얼로그 → 해당 타입과 버튼 모두 삭제

#### 버튼 관리 카드
- 제목: "🎛️ 버튼 관리"
- 타입 선택 드롭다운 (어느 타입의 버튼을 관리할지)
- 추가 폼: [버튼이름 입력] [값 입력] / 아래에 "＋ 버튼 추가" 전체 너비 버튼
- 힌트: "※ 양수(+) / 음수(-) 모두 가능합니다"
- 버튼 목록:
  - 각 행: [이름(굵게)] [값(색상)] [수정] [삭제]
  - 수정 클릭 시 인라인 편집 모드 (이름 input + 값 input + 저장/취소)
  - 삭제 시 confirm 다이얼로그

---

## 3. 디자인 시스템 (완전히 동일하게 구현)

### 색상 팔레트 (다크 테마)
```
배경(bg):     #0d0e12
카드1(s1):    #16181f
카드2(s2):    #1e2029
카드3(s3):    #272a36
테두리:       #2e3140
파랑(blue):   #4f8ef7
파랑연(lo):   rgba(79,142,247,0.18)
초록:         #34c98a
빨강:         #f05e5e
빨강연(lo):   rgba(240,94,94,0.15)
텍스트:       #dde0ee
보조글씨:     #8890aa
```

### 폰트
- 일반: Noto Sans KR (한글)
- 숫자/모노: JetBrains Mono

### 상태바/네비게이션바
- 배경: #0d0e12 (앱과 동일)
- 아이콘: 밝은색 (라이트 아이콘)

### 주요 컴포넌트 스타일
- 모서리: 14~18dp 둥근 모서리
- 테두리: 1.5dp, #2e3140
- 탭바: 전체 너비, 내부 둥근 탭
- 카드: 배경 #16181f, 18dp radius
- 버튼 누를 때: scale(0.95~0.97) 축소 애니메이션

---

## 4. 데이터 모델 (SQLite/Room)

### 테이블 구조
```sql
-- 타입 테이블
CREATE TABLE preset_types (
    id      INTEGER PRIMARY KEY AUTOINCREMENT,
    name    TEXT    NOT NULL UNIQUE,
    sort_order INTEGER DEFAULT 0
);

-- 버튼 테이블
CREATE TABLE preset_buttons (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    type_id  INTEGER NOT NULL REFERENCES preset_types(id) ON DELETE CASCADE,
    label    TEXT    NOT NULL,
    value    REAL    NOT NULL,
    sort_order INTEGER DEFAULT 0
);
```

### Room Entity / DAO 구성
- `PresetType` entity
- `PresetButton` entity
- `PresetTypeDao`: insert, delete, getAll
- `PresetButtonDao`: insert, update, delete, getByTypeId
- `AppDatabase`: Room database 싱글톤

---

## 5. 추천 Android 앱 아키텍처

```
app/
├── data/
│   ├── db/
│   │   ├── AppDatabase.kt
│   │   ├── PresetType.kt        (Entity)
│   │   ├── PresetButton.kt      (Entity)
│   │   ├── PresetTypeDao.kt
│   │   └── PresetButtonDao.kt
│   └── repository/
│       └── PresetRepository.kt
├── ui/
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   ├── screen/
│   │   ├── CalcScreen.kt        (계산기 탭)
│   │   └── SettingsScreen.kt    (설정 탭)
│   ├── component/
│   │   ├── PresetButton.kt
│   │   ├── NumericKeypad.kt
│   │   ├── CalcDisplay.kt
│   │   └── Toast.kt
│   └── viewmodel/
│       ├── CalcViewModel.kt
│       └── SettingsViewModel.kt
└── MainActivity.kt
```

### 주요 의존성 (build.gradle)
```kotlin
// Jetpack Compose
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.activity:activity-compose:1.8.2")

// Room
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
kapt("androidx.room:room-compiler:2.6.1")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

// Coroutines
implementation("kotlinx-coroutines-android:1.7.3")

// Google Fonts
implementation("androidx.compose.ui:ui-text-google-fonts:1.6.1")
```

---

## 6. 개발 환경 (이미 설치 완료)

| 항목 | 경로/버전 |
|------|-----------|
| Java | `~/jdk-17.0.2` (JDK 17) |
| Android SDK | `~/android-sdk` |
| Build Tools | `34.0.0` |
| Platform | `android-34` |
| 에뮬레이터 | Pixel 7, Android 14 (API 34), x86_64 |
| AVD 이름 | `Pixel7_API34` |
| 프로젝트 위치 | `/home/minho/PycharmProjects/calc/android-app/` |

### 빌드 명령어
```bash
export JAVA_HOME=~/jdk-17.0.2
export ANDROID_HOME=~/android-sdk
export PATH=$JAVA_HOME/bin:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH

# 에뮬레이터 실행
export DISPLAY=:1
$ANDROID_HOME/emulator/emulator -avd Pixel7_API34 -no-snapshot-load -gpu swiftshader_indirect -no-boot-anim -no-window -memory 2048 &

# adb 연결 대기
adb wait-for-device

# 빌드
cd /home/minho/PycharmProjects/calc/android-app
./gradlew assembleDebug

# APK 설치
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 앱 실행
adb shell am start -n com.presetcalc.app/.MainActivity

# 스크린샷 확인
adb shell screencap -p /sdcard/sc.png && adb pull /sdcard/sc.png /tmp/sc.png
```

---

## 7. 현재 진행 상황

| 작업 | 상태 |
|------|------|
| HTML/GAS 웹앱 분석 | ✅ 완료 |
| Java 17 설치 | ✅ 완료 (`~/jdk-17.0.2`) |
| Android SDK 설치 | ✅ 완료 (`~/android-sdk`) |
| Pixel 7 에뮬레이터 AVD 생성 | ✅ 완료 (`Pixel7_API34`) |
| 기존 WebView 래퍼 앱 빌드 | ✅ 완료 (임시, 이제 교체 예정) |
| **네이티브 Compose 앱 개발** | 🔲 **새 대화창에서 시작** |

---

## 8. 새 대화창에서 할 작업 지시

```
다음을 순서대로 진행해줘:

1. /home/minho/PycharmProjects/calc/ANDROID_PROJECT_BRIEFING.md 를 읽어서
   전체 스펙을 파악해줘.

2. /home/minho/PycharmProjects/calc/android-app/ 폴더를 완전히 새로운
   Jetpack Compose 기반 네이티브 앱으로 교체해줘.
   - Room DB로 로컬 저장
   - 브리핑 문서의 디자인 시스템 그대로 구현
   - 계산기 탭 + 설정 탭 완전 구현

3. 에뮬레이터를 켜서 직접 테스트해줘:
   - DISPLAY=:1 환경에서 Pixel7_API34 AVD 실행
   - APK 빌드 후 adb install
   - adb screencap으로 스크린샷 찍어서 확인
```

---

## 9. 참고: 기존 파일 위치

| 파일 | 설명 |
|------|------|
| `/home/minho/PycharmProjects/calc/index_final_mobile (4).html` | 원본 웹앱 (UI/로직 참고용) |
| `/home/minho/PycharmProjects/calc/Code_final.gs` | GAS 백엔드 (DB 구조 참고용) |
| `/home/minho/PycharmProjects/calc/android-app/` | Android 프로젝트 루트 |
| `/home/minho/PycharmProjects/calc/demo.html` | UI 프리뷰 정적 HTML |

---

*이 문서는 새 대화창에서 컨텍스트 복원을 위해 자동 생성되었습니다.*
