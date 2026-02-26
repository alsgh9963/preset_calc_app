package com.presetcalc.app.ui.screen;

import androidx.compose.animation.core.*;
import androidx.compose.foundation.*;
import androidx.compose.foundation.layout.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.*;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import com.presetcalc.app.data.db.PresetButton;
import com.presetcalc.app.data.db.PresetType;
import com.presetcalc.app.ui.theme.*;
import com.presetcalc.app.ui.viewmodel.CalcUiState;
import com.presetcalc.app.ui.viewmodel.CalcViewModel;
import java.text.DecimalFormat;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0003\u001a\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0003\u001a\\\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0016\u00a2\u0006\u0002\b\u0018\u00a2\u0006\u0002\b\u0019H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001b\u001aP\u0010\u001c\u001a\u00020\u00042\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a0\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0003\u001a2\u0010&\u001a\u00020\u00042\f\u0010\'\u001a\b\u0012\u0004\u0012\u00020#0(2\u0006\u0010$\u001a\u00020%2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00040\u0016H\u0003\u001a4\u0010*\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0(2\b\u0010-\u001a\u0004\u0018\u00010,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00040\u0016H\u0003\u001a\u0010\u0010/\u001a\u0002002\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\f\u00101\u001a\u00020\u000e*\u000202H\u0002\u001a\f\u00103\u001a\u00020\u000e*\u00020\u000eH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00064"}, d2 = {"dblFmt", "Ljava/text/DecimalFormat;", "intFmt", "CalcDisplay", "", "state", "Lcom/presetcalc/app/ui/viewmodel/CalcUiState;", "modifier", "Landroidx/compose/ui/Modifier;", "CalcScreen", "viewModel", "Lcom/presetcalc/app/ui/viewmodel/CalcViewModel;", "EmptyHint", "text", "", "KbdBtn", "bg", "Landroidx/compose/ui/graphics/Color;", "border", "onClick", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "KbdBtn-1wkBAMs", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "NumericKeypad", "onDigit", "onBack", "onConfirm", "onReset", "PresetBtn", "button", "Lcom/presetcalc/app/data/db/PresetButton;", "isEnabled", "", "PresetGrid", "buttons", "", "onPresetClick", "TypeDropdown", "types", "Lcom/presetcalc/app/data/db/PresetType;", "selectedType", "onTypeSelect", "buildFormula", "Landroidx/compose/ui/text/AnnotatedString;", "fmt", "", "fmtBuffer", "app_debug"})
public final class CalcScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.text.DecimalFormat intFmt = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.text.DecimalFormat dblFmt = null;
    
    private static final java.lang.String fmt(double $this$fmt) {
        return null;
    }
    
    private static final java.lang.String fmtBuffer(java.lang.String $this$fmtBuffer) {
        return null;
    }
    
    private static final androidx.compose.ui.text.AnnotatedString buildFormula(com.presetcalc.app.ui.viewmodel.CalcUiState state) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CalcScreen(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.ui.viewmodel.CalcViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void TypeDropdown(java.util.List<com.presetcalc.app.data.db.PresetType> types, com.presetcalc.app.data.db.PresetType selectedType, kotlin.jvm.functions.Function1<? super com.presetcalc.app.data.db.PresetType, kotlin.Unit> onTypeSelect) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CalcDisplay(com.presetcalc.app.ui.viewmodel.CalcUiState state, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PresetGrid(java.util.List<com.presetcalc.app.data.db.PresetButton> buttons, boolean isEnabled, kotlin.jvm.functions.Function1<? super com.presetcalc.app.data.db.PresetButton, kotlin.Unit> onPresetClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PresetBtn(com.presetcalc.app.data.db.PresetButton button, boolean isEnabled, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NumericKeypad(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDigit, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onConfirm, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onReset, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void EmptyHint(java.lang.String text) {
    }
}