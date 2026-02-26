package com.presetcalc.app.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.presetcalc.app.data.db.PresetButton;
import com.presetcalc.app.data.db.PresetType;
import com.presetcalc.app.data.repository.PresetRepository;
import kotlinx.coroutines.flow.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u00a2\u0006\u0002\u0010\u0011J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u000f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\nH\u00c6\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\t\u0010*\u001a\u00020\u000eH\u00c6\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H\u00c6\u0003Jj\u0010,\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00100\u001a\u00020\u0006H\u00d6\u0001J\t\u00101\u001a\u00020\nH\u00d6\u0001R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\f8F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001dR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016\u00a8\u00062"}, d2 = {"Lcom/presetcalc/app/ui/viewmodel/CalcUiState;", "", "types", "", "Lcom/presetcalc/app/data/db/PresetType;", "selectedTypeId", "", "buttons", "Lcom/presetcalc/app/data/db/PresetButton;", "inputBuffer", "", "baseValue", "", "isConfirmed", "", "btnClicks", "Lcom/presetcalc/app/ui/viewmodel/BtnClick;", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;ZLjava/util/List;)V", "getBaseValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getBtnClicks", "()Ljava/util/List;", "getButtons", "currentValue", "getCurrentValue", "()D", "getInputBuffer", "()Ljava/lang/String;", "()Z", "selectedType", "getSelectedType", "()Lcom/presetcalc/app/data/db/PresetType;", "getSelectedTypeId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTypes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;ZLjava/util/List;)Lcom/presetcalc/app/ui/viewmodel/CalcUiState;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class CalcUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.presetcalc.app.data.db.PresetType> types = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer selectedTypeId = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.presetcalc.app.data.db.PresetButton> buttons = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String inputBuffer = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double baseValue = null;
    private final boolean isConfirmed = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.presetcalc.app.ui.viewmodel.BtnClick> btnClicks = null;
    
    public CalcUiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetType> types, @org.jetbrains.annotations.Nullable()
    java.lang.Integer selectedTypeId, @org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetButton> buttons, @org.jetbrains.annotations.NotNull()
    java.lang.String inputBuffer, @org.jetbrains.annotations.Nullable()
    java.lang.Double baseValue, boolean isConfirmed, @org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.ui.viewmodel.BtnClick> btnClicks) {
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getInputBuffer() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getBaseValue() {
        return null;
    }
    
    public final boolean isConfirmed() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.presetcalc.app.ui.viewmodel.BtnClick> getBtnClicks() {
        return null;
    }
    
    public final double getCurrentValue() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.presetcalc.app.data.db.PresetType getSelectedType() {
        return null;
    }
    
    public CalcUiState() {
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component5() {
        return null;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.presetcalc.app.ui.viewmodel.BtnClick> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.presetcalc.app.ui.viewmodel.CalcUiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetType> types, @org.jetbrains.annotations.Nullable()
    java.lang.Integer selectedTypeId, @org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.data.db.PresetButton> buttons, @org.jetbrains.annotations.NotNull()
    java.lang.String inputBuffer, @org.jetbrains.annotations.Nullable()
    java.lang.Double baseValue, boolean isConfirmed, @org.jetbrains.annotations.NotNull()
    java.util.List<com.presetcalc.app.ui.viewmodel.BtnClick> btnClicks) {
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