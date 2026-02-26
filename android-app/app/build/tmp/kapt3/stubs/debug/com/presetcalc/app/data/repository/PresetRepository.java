package com.presetcalc.app.data.repository;

import com.presetcalc.app.data.db.*;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001e0\u001dJ\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001e0\u001d2\u0006\u0010\t\u001a\u00020\nJ\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/presetcalc/app/data/repository/PresetRepository;", "", "typeDao", "Lcom/presetcalc/app/data/db/PresetTypeDao;", "buttonDao", "Lcom/presetcalc/app/data/db/PresetButtonDao;", "(Lcom/presetcalc/app/data/db/PresetTypeDao;Lcom/presetcalc/app/data/db/PresetButtonDao;)V", "addButton", "", "typeId", "", "label", "", "value", "", "(ILjava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addType", "name", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteButton", "", "button", "Lcom/presetcalc/app/data/db/PresetButton;", "(Lcom/presetcalc/app/data/db/PresetButton;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteType", "type", "Lcom/presetcalc/app/data/db/PresetType;", "(Lcom/presetcalc/app/data/db/PresetType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllTypes", "Lkotlinx/coroutines/flow/Flow;", "", "getButtonsByType", "getButtonsByTypeOnce", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateButton", "app_debug"})
public final class PresetRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.presetcalc.app.data.db.PresetTypeDao typeDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.presetcalc.app.data.db.PresetButtonDao buttonDao = null;
    
    public PresetRepository(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetTypeDao typeDao, @org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetButtonDao buttonDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.presetcalc.app.data.db.PresetType>> getAllTypes() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addType(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteType(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetType type, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.presetcalc.app.data.db.PresetButton>> getButtonsByType(int typeId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getButtonsByTypeOnce(int typeId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.presetcalc.app.data.db.PresetButton>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addButton(int typeId, @org.jetbrains.annotations.NotNull()
    java.lang.String label, double value, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateButton(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetButton button, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteButton(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.data.db.PresetButton button, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}