package com.presetcalc.app;

import android.app.Application;
import com.presetcalc.app.data.db.AppDatabase;
import com.presetcalc.app.data.repository.PresetRepository;

/**
 * 앱 수명 동안 Repository를 하나만 유지.
 * Activity 재생성(화면 회전 등)마다 중복 생성되는 문제 방지.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t"}, d2 = {"Lcom/presetcalc/app/App;", "Landroid/app/Application;", "()V", "repository", "Lcom/presetcalc/app/data/repository/PresetRepository;", "getRepository", "()Lcom/presetcalc/app/data/repository/PresetRepository;", "repository$delegate", "Lkotlin/Lazy;", "app_debug"})
public final class App extends android.app.Application {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy repository$delegate = null;
    
    public App() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.presetcalc.app.data.repository.PresetRepository getRepository() {
        return null;
    }
}