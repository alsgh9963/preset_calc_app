package com.presetcalc.app.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.presetcalc.app.data.db.PresetButton;
import com.presetcalc.app.data.db.PresetType;
import com.presetcalc.app.data.repository.PresetRepository;
import kotlinx.coroutines.flow.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u000fJ\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006 "}, d2 = {"Lcom/presetcalc/app/ui/viewmodel/CalcViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/presetcalc/app/data/repository/PresetRepository;", "(Lcom/presetcalc/app/data/repository/PresetRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/presetcalc/app/ui/viewmodel/CalcUiState;", "buttonsJob", "Lkotlinx/coroutines/Job;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "backspace", "", "clickPreset", "button", "Lcom/presetcalc/app/data/db/PresetButton;", "confirmBase", "inputNum", "n", "", "loadButtons", "typeId", "", "(Ljava/lang/Integer;)V", "resetAll", "selectType", "type", "Lcom/presetcalc/app/data/db/PresetType;", "Factory", "app_debug"})
public final class CalcViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.presetcalc.app.data.repository.PresetRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.presetcalc.app.ui.viewmodel.CalcUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.presetcalc.app.ui.viewmodel.CalcUiState> state = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job buttonsJob;
    
    public CalcViewModel(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.repository.PresetRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.presetcalc.app.ui.viewmodel.CalcUiState> getState() {
        return null;
    }
    
    public final void selectType(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetType type) {
    }
    
    private final void loadButtons(java.lang.Integer typeId) {
    }
    
    public final void inputNum(@org.jetbrains.annotations.NotNull()
    java.lang.String n) {
    }
    
    public final void backspace() {
    }
    
    public final void confirmBase() {
    }
    
    public final void resetAll() {
    }
    
    public final void clickPreset(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetButton button) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u0002H\u0006\"\b\b\u0000\u0010\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\tH\u0016\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/presetcalc/app/ui/viewmodel/CalcViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "repo", "Lcom/presetcalc/app/data/repository/PresetRepository;", "(Lcom/presetcalc/app/data/repository/PresetRepository;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "app_debug"})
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