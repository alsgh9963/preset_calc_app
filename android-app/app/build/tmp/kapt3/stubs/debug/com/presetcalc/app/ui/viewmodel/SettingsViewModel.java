package com.presetcalc.app.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.presetcalc.app.data.db.PresetButton;
import com.presetcalc.app.data.db.PresetType;
import com.presetcalc.app.data.repository.PresetRepository;
import kotlinx.coroutines.flow.*;
import org.json.JSONArray;
import org.json.JSONObject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001.B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0011J\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u000fJ\u000e\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0011J\u0017\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002\u00a2\u0006\u0002\u0010&J\u0016\u0010\'\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010(\u001a\u00020%J\u000e\u0010)\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%J\u0015\u0010*\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%\u00a2\u0006\u0002\u0010&J\u001e\u0010+\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0011R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006/"}, d2 = {"Lcom/presetcalc/app/ui/viewmodel/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/presetcalc/app/data/repository/PresetRepository;", "(Lcom/presetcalc/app/data/repository/PresetRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/presetcalc/app/ui/viewmodel/SettingsUiState;", "buttonsJob", "Lkotlinx/coroutines/Job;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "addButton", "", "label", "", "value", "addType", "name", "buildShareJson", "typeName", "buttons", "", "Lcom/presetcalc/app/data/db/PresetButton;", "clearImportMessage", "deleteButton", "button", "deleteType", "type", "Lcom/presetcalc/app/data/db/PresetType;", "dismissShareQr", "importFromQr", "json", "loadButtons", "typeId", "", "(Ljava/lang/Integer;)V", "moveButton", "direction", "prepareShareQr", "selectType", "updateButton", "newLabel", "newValue", "Factory", "app_debug"})
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.presetcalc.app.data.repository.PresetRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.presetcalc.app.ui.viewmodel.SettingsUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.presetcalc.app.ui.viewmodel.SettingsUiState> state = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job buttonsJob;
    
    public SettingsViewModel(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.repository.PresetRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.presetcalc.app.ui.viewmodel.SettingsUiState> getState() {
        return null;
    }
    
    public final void selectType(@org.jetbrains.annotations.Nullable()
    java.lang.Integer typeId) {
    }
    
    private final void loadButtons(java.lang.Integer typeId) {
    }
    
    public final void addType(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void deleteType(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetType type) {
    }
    
    public final void addButton(@org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void updateButton(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetButton button, @org.jetbrains.annotations.NotNull()
    java.lang.String newLabel, @org.jetbrains.annotations.NotNull()
    java.lang.String newValue) {
    }
    
    public final void deleteButton(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetButton button) {
    }
    
    /**
     * 타입 + 버튼 목록을 JSON으로 변환해 QR 다이얼로그 표시
     */
    public final void prepareShareQr(int typeId) {
    }
    
    public final void dismissShareQr() {
    }
    
    /**
     * QR 스캔 결과 JSON을 파싱해 DB에 저장
     */
    public final void importFromQr(@org.jetbrains.annotations.NotNull()
    java.lang.String json) {
    }
    
    public final void clearImportMessage() {
    }
    
    private final java.lang.String buildShareJson(java.lang.String typeName, java.util.List<com.presetcalc.app.data.db.PresetButton> buttons) {
        return null;
    }
    
    /**
     * direction: -1 = 위로, +1 = 아래로
     */
    public final void moveButton(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetButton button, int direction) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u0002H\u0006\"\b\b\u0000\u0010\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\tH\u0016\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/presetcalc/app/ui/viewmodel/SettingsViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "repo", "Lcom/presetcalc/app/data/repository/PresetRepository;", "(Lcom/presetcalc/app/data/repository/PresetRepository;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "app_debug"})
    public static final class Factory implements androidx.lifecycle.ViewModelProvider.Factory {
        @org.jetbrains.annotations.NotNull()
        private final com.presetcalc.app.data.repository.PresetRepository repo = null;
        
        public Factory(@org.jetbrains.annotations.NotNull()
        com.presetcalc.app.data.repository.PresetRepository repo) {
            super();
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public <T extends androidx.lifecycle.ViewModel>T create(@org.jetbrains.annotations.NotNull()
        java.lang.Class<T> modelClass) {
            return null;
        }
    }
}