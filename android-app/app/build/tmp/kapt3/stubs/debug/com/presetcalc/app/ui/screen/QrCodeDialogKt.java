package com.presetcalc.app.ui.screen;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.presetcalc.app.ui.theme.*;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a8\u0006\f"}, d2 = {"QrCodeDialog", "", "typeName", "", "jsonText", "onDismiss", "Lkotlin/Function0;", "generateQrBitmap", "Landroid/graphics/Bitmap;", "text", "size", "", "app_debug"})
public final class QrCodeDialogKt {
    
    /**
     * QR 코드를 화면에 표시하는 다이얼로그.
     * 타입명과 JSON 문자열을 받아 QR 이미지를 생성·표시한다.
     */
    @androidx.compose.runtime.Composable()
    public static final void QrCodeDialog(@org.jetbrains.annotations.NotNull()
    java.lang.String typeName, @org.jetbrains.annotations.NotNull()
    java.lang.String jsonText, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
    
    /**
     * ZXing으로 QR 코드 Bitmap 생성
     */
    @org.jetbrains.annotations.NotNull()
    public static final android.graphics.Bitmap generateQrBitmap(@org.jetbrains.annotations.NotNull()
    java.lang.String text, int size) {
        return null;
    }
}