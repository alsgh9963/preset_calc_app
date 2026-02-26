package com.presetcalc.app.ui.screen;

import androidx.compose.foundation.*;
import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextOverflow;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;
import com.presetcalc.app.data.db.PresetButton;
import com.presetcalc.app.data.db.PresetType;
import com.presetcalc.app.ui.theme.*;
import com.presetcalc.app.ui.viewmodel.SettingsViewModel;
import java.text.DecimalFormat;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\u001a\\\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0003\u001aX\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0003\u001a\u00b1\u0001\u0010\u0017\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00192\u0014\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00030\b2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030 2\u001e\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\b2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030 H\u0003\u00a2\u0006\u0002\u0010%\u001a,\u0010&\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0003\u001aJ\u0010*\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b0\u00101\u001a&\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00112\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0003\u001a?\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00052\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001c2\u001c\u00109\u001a\u0018\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\u0002\b;\u00a2\u0006\u0002\b<H\u0003\u00a2\u0006\u0002\u0010=\u001a\u001a\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010,\u001a\u00020-H\u0007\u001a`\u0010A\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00030\b2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\b2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0003\u001a,\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u001a2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0003\u001a\b\u0010G\u001a\u00020HH\u0003\u001a\f\u0010\u0000\u001a\u00020\u0005*\u00020IH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006J"}, d2 = {"sFmt", "Ljava/text/DecimalFormat;", "BtnEditRow", "", "label", "", "value", "onLabelChange", "Lkotlin/Function1;", "onValueChange", "onSave", "Lkotlin/Function0;", "onCancel", "BtnRow", "btn", "Lcom/presetcalc/app/data/db/PresetButton;", "isFirst", "", "isLast", "onMoveUp", "onMoveDown", "onEdit", "onDelete", "ButtonManagementCard", "types", "", "Lcom/presetcalc/app/data/db/PresetType;", "selectedTypeId", "", "buttons", "onTypeSelect", "onAddButton", "Lkotlin/Function2;", "onUpdateButton", "Lkotlin/Function3;", "onDeleteButton", "onMoveButton", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "ConfirmDialog", "message", "onConfirm", "onDismiss", "DarkTextField", "placeholder", "modifier", "Landroidx/compose/ui/Modifier;", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "DarkTextField-l6dddJE", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;I)V", "IconTextButton", "text", "enabled", "onClick", "SettingsCard", "title", "badge", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "SettingsScreen", "viewModel", "Lcom/presetcalc/app/ui/viewmodel/SettingsViewModel;", "TypeManagementCard", "onAdd", "onShareQr", "onScanQr", "TypeTag", "type", "settingsTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "", "app_debug"})
public final class SettingsScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.text.DecimalFormat sFmt = null;
    
    private static final java.lang.String sFmt(double $this$sFmt) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SettingsScreen(@org.jetbrains.annotations.NotNull()
    com.presetcalc.app.ui.viewmodel.SettingsViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TypeManagementCard(java.util.List<com.presetcalc.app.data.db.PresetType> types, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onAdd, kotlin.jvm.functions.Function1<? super com.presetcalc.app.data.db.PresetType, kotlin.Unit> onDelete, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onShareQr, kotlin.jvm.functions.Function0<kotlin.Unit> onScanQr) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TypeTag(com.presetcalc.app.data.db.PresetType type, kotlin.jvm.functions.Function0<kotlin.Unit> onShareQr, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ButtonManagementCard(java.util.List<com.presetcalc.app.data.db.PresetType> types, java.lang.Integer selectedTypeId, java.util.List<com.presetcalc.app.data.db.PresetButton> buttons, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onTypeSelect, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> onAddButton, kotlin.jvm.functions.Function3<? super com.presetcalc.app.data.db.PresetButton, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> onUpdateButton, kotlin.jvm.functions.Function1<? super com.presetcalc.app.data.db.PresetButton, kotlin.Unit> onDeleteButton, kotlin.jvm.functions.Function2<? super com.presetcalc.app.data.db.PresetButton, ? super java.lang.Integer, kotlin.Unit> onMoveButton) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void BtnRow(com.presetcalc.app.data.db.PresetButton btn, boolean isFirst, boolean isLast, kotlin.jvm.functions.Function0<kotlin.Unit> onMoveUp, kotlin.jvm.functions.Function0<kotlin.Unit> onMoveDown, kotlin.jvm.functions.Function0<kotlin.Unit> onEdit, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void IconTextButton(java.lang.String text, boolean enabled, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void BtnEditRow(java.lang.String label, java.lang.String value, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onLabelChange, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onValueChange, kotlin.jvm.functions.Function0<kotlin.Unit> onSave, kotlin.jvm.functions.Function0<kotlin.Unit> onCancel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SettingsCard(java.lang.String title, java.lang.Integer badge, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.ColumnScope, kotlin.Unit> content) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final androidx.compose.material3.TextFieldColors settingsTextFieldColors() {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ConfirmDialog(java.lang.String message, kotlin.jvm.functions.Function0<kotlin.Unit> onConfirm, kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
}