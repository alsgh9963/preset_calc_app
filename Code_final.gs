// ============================================================
//  프리셋 계산기 — Code.gs
//
//  [배포 설정]
//  스크립트 유형  : Standalone Script (구글 시트 불필요)
//  다음 사용자로 실행 : 웹 앱에 액세스하는 사용자
//  액세스 권한   : Google 계정이 있는 모든 사용자
//
//  [데이터 구조]
//  Types  시트 : | TypeName |
//  Buttons 시트 : | TypeName | ButtonLabel | Value |
//               Value는 정수(양수/음수 모두 가능, 예: 10, -5, 100)
// ============================================================

const DB_FILE_NAME  = 'PresetCalc_DB';
const SHEET_TYPES   = 'Types';
const SHEET_BUTTONS = 'Buttons';

// ── 진입점 ──────────────────────────────────────────────────
function doGet() {
  return HtmlService.createHtmlOutputFromFile('index')
    .setTitle('프리셋 계산기')
    .setXFrameOptionsMode(HtmlService.XFrameOptionsMode.ALLOWALL);
}

// ── 사용자 DB 가져오기 (없으면 자동 생성) ────────────────────
function getUserSpreadsheet() {
  const files = DriveApp.getFilesByName(DB_FILE_NAME);
  if (files.hasNext()) {
    const ss = SpreadsheetApp.openById(files.next().getId());
    ensureSheets(ss);
    return ss;
  }
  const ss = SpreadsheetApp.create(DB_FILE_NAME);
  ensureSheets(ss);
  return ss;
}

function ensureSheets(ss) {
  if (!ss.getSheetByName(SHEET_TYPES)) {
    const ts = ss.insertSheet(SHEET_TYPES);
    ts.appendRow(['TypeName']);
    ts.getRange(1, 1).setFontWeight('bold');
  }
  if (!ss.getSheetByName(SHEET_BUTTONS)) {
    const bs = ss.insertSheet(SHEET_BUTTONS);
    bs.appendRow(['TypeName', 'ButtonLabel', 'Value']);
    bs.getRange(1, 1, 1, 3).setFontWeight('bold');
  }
}

// ── DB URL 반환 (앱 내 "시트 열기" 버튼용) ──────────────────
function getDbUrl() {
  return getUserSpreadsheet().getUrl();
}

// ── 초기 데이터 한번에 가져오기 ────────────────────────────
function getInitialData() {
  const types = getTypes();
  const buttons = {};
  
  types.forEach(t => {
    buttons[t] = getButtons(t);
  });
  
  return {
    types: types,
    buttons: buttons,
    url: getDbUrl()
  };
}

// ────────────────────────────────────────────────────────────
//  Types CRUD
// ────────────────────────────────────────────────────────────

function getTypes() {
  const sheet = getUserSpreadsheet().getSheetByName(SHEET_TYPES);
  const data  = sheet.getDataRange().getValues();
  return data.slice(1).map(r => String(r[0])).filter(v => v !== '');
}

function addType(typeName) {
  typeName = typeName.trim();
  if (!typeName) throw new Error('타입 이름을 입력하세요.');
  if (getTypes().includes(typeName)) throw new Error('이미 존재하는 타입입니다.');
  getUserSpreadsheet().getSheetByName(SHEET_TYPES).appendRow([typeName]);
  return getTypes();
}

function deleteType(typeName) {
  const ss = getUserSpreadsheet();

  // Types 시트에서 삭제
  const ts    = ss.getSheetByName(SHEET_TYPES);
  const tData = ts.getDataRange().getValues();
  for (let i = tData.length - 1; i >= 1; i--) {
    if (String(tData[i][0]) === typeName) ts.deleteRow(i + 1);
  }

  // Buttons 시트에서 해당 타입 버튼 전부 삭제
  const bs    = ss.getSheetByName(SHEET_BUTTONS);
  const bData = bs.getDataRange().getValues();
  for (let i = bData.length - 1; i >= 1; i--) {
    if (String(bData[i][0]) === typeName) bs.deleteRow(i + 1);
  }

  return getTypes();
}

// ────────────────────────────────────────────────────────────
//  Buttons CRUD
// ────────────────────────────────────────────────────────────

function getButtons(typeName) {
  const sheet = getUserSpreadsheet().getSheetByName(SHEET_BUTTONS);
  const data  = sheet.getDataRange().getValues();
  return data.slice(1)
    .filter(r => String(r[0]) === typeName && r[1] !== '')
    .map(r => ({ label: String(r[1]), value: Number(r[2]) }));
}

function addButton(typeName, label, value) {
  label = label.trim();
  value = Number(value);
  if (!typeName || !label) throw new Error('타입과 버튼 이름을 입력하세요.');
  if (isNaN(value))         throw new Error('값은 숫자여야 합니다.');
  getUserSpreadsheet().getSheetByName(SHEET_BUTTONS).appendRow([typeName, label, value]);
  return getButtons(typeName);
}

// 버튼 수정: 해당 행을 찾아서 label/value 업데이트
function updateButton(typeName, oldLabel, newLabel, newValue) {
  newLabel = newLabel.trim();
  newValue = Number(newValue);
  if (!newLabel) throw new Error('버튼 이름을 입력하세요.');
  if (isNaN(newValue)) throw new Error('값은 숫자여야 합니다.');

  const sheet = getUserSpreadsheet().getSheetByName(SHEET_BUTTONS);
  const data  = sheet.getDataRange().getValues();
  for (let i = 1; i < data.length; i++) {
    if (String(data[i][0]) === typeName && String(data[i][1]) === oldLabel) {
      sheet.getRange(i + 1, 2).setValue(newLabel);
      sheet.getRange(i + 1, 3).setValue(newValue);
      return getButtons(typeName);
    }
  }
  throw new Error('버튼을 찾을 수 없습니다.');
}

function deleteButton(typeName, label) {
  const sheet = getUserSpreadsheet().getSheetByName(SHEET_BUTTONS);
  const data  = sheet.getDataRange().getValues();
  for (let i = data.length - 1; i >= 1; i--) {
    if (String(data[i][0]) === typeName && String(data[i][1]) === label) {
      sheet.deleteRow(i + 1);
    }
  }
  return getButtons(typeName);
}
