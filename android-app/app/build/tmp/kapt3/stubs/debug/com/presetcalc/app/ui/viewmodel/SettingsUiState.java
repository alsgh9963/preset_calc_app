package com.presetcalc.app.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.presetcalc.app.data.db.PresetButton;
import com.presetcalc.app.data.db.PresetType;
import com.presetcalc.app.data.repository.PresetRepository;
import kotlinx.coroutines.flow.*;
import org.json.JSONArray;
import org.json.JSONObject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J^\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00d6\u0001J\t\u0010#\u001a\u00020\u000bH\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f\u00a8\u0006$"}, d2 = {"Lcom/presetcalc/app/ui/viewmodel/SettingsUiState;", "", "types", "", "Lcom/presetcalc/app/data/db/PresetType;", "selectedTypeId", "", "buttons", "Lcom/presetcalc/app/data/db/PresetButton;", "qrShareData", "Lkotlin/Pair;", "", "importMessage", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lkotlin/Pair;Ljava/lang/String;)V", "getButtons", "()Ljava/util/List;", "getImportMessage", "()Ljava/lang/String;", "getQrShareData", "()Lkotlin/Pair;", "getSelectedTypeId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTypes", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lkotlin/Pair;Ljava/lang/String;)Lcom/presetcalc/app/ui/viewmodel/SettingsUiState;", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class SettingsUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.presetcalc.app.data.db.PresetType> types = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer selectedTypeId = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.presetcalc.app.data.db.PresetButton> buttons = null;
    
    /**
     * non-null 이면 QR 공유 다이얼로그 표시: Pair(타입명, JSON)
     */
    @org.jetbrains.annotations.Nullable()
    private final kotlin.Pair<java.lang.String, java.lang.String> qrShareData = null;
    
    /**
     * QR 가져오기 결과 메시지
     */
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String importMessage = null;
    
    public SettingsUiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetType> types, @org.jetbrains.annotations.Nullable()
    java.lang.Integer selectedTypeId, @org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetButton> buttons, @org.jetbrains.annotations.Nullable()
    kotlin.Pair<java.lang.String, java.lang.String> qrShareData, @org.jetbrains.annotations.Nullable()
    java.lang.String importMessage) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.presetcalc.app.data.db.PresetType> getTypes() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getSelectedTypeId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.presetcalc.app.data.db.PresetButton> getButtons() {
        return null;
    }
    
    /**
     * non-null 이면 QR 공유 다이얼로그 표시: Pair(타입명, JSON)
     */
    @org.jetbrains.annotations.Nullable()
    public final kotlin.Pair<java.lang.String, java.lang.String> getQrShareData() {
        return null;
    }
    
    /**
     * QR 가져오기 결과 메시지
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getImportMessage() {
        return null;
    }
    
    public SettingsUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.presetcalc.app.data.db.PresetType> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.presetcalc.app.data.db.PresetButton> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.Pair<java.lang.String, java.lang.String> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.presetcalc.app.ui.viewmodel.SettingsUiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetType> types, @org.jetbrains.annotations.Nullable()
    java.lang.Integer selectedTypeId, @org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetButton> buttons, @org.jetbrains.annotations.Nullable()
    kotlin.Pair<java.lang.String, java.lang.String> qrShareData, @org.jetbrains.annotations.Nullable()
    java.lang.String importMessage) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}