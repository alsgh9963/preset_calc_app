package com.presetcalc.app.ui.screen

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.MultiFormatWriter
import com.journeyapps.barcodescanner.BarcodeEncoder
import com.presetcalc.app.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * QR 코드를 화면에 표시하는 다이얼로그.
 * 타입명과 JSON 문자열을 받아 QR 이미지를 생성·표시한다.
 */
@Composable
fun QrCodeDialog(
    typeName: String,
    jsonText: String,
    onDismiss: () -> Unit
) {
    var qrBitmap by remember { mutableStateOf<Bitmap?>(null) }

    // 백그라운드에서 QR 생성 (UI 스레드 블로킹 방지)
    LaunchedEffect(jsonText) {
        qrBitmap = withContext(Dispatchers.Default) {
            generateQrBitmap(jsonText)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor   = Surface2,
        shape            = RoundedCornerShape(18.dp),
        title = {
            Text(
                text       = "'$typeName' QR 공유",
                color      = TextMain,
                fontWeight = FontWeight.Bold,
                fontSize   = 16.sp
            )
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier            = Modifier.fillMaxWidth()
            ) {
                if (qrBitmap != null) {
                    // 흰 배경 패딩 (QR은 흰 배경이어야 잘 스캔됨)
                    Box(
                        modifier          = Modifier
                            .size(280.dp)
                            .background(Color.White, RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        contentAlignment  = Alignment.Center
                    ) {
                        Image(
                            bitmap             = qrBitmap!!.asImageBitmap(),
                            contentDescription = "QR 코드",
                            modifier           = Modifier.fillMaxSize(),
                            filterQuality      = FilterQuality.None   // QR은 픽셀 그대로 유지
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text      = "상대방이 QR 가져오기로 스캔하면\n자동으로 저장됩니다",
                        color     = TextSub,
                        fontSize  = 12.sp,
                        textAlign = TextAlign.Center
                    )
                } else {
                    // 생성 중 로딩 표시
                    Box(
                        modifier         = Modifier.size(280.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Blue)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("닫기", color = TextSub, fontWeight = FontWeight.Bold)
            }
        }
    )
}

/** ZXing으로 QR 코드 Bitmap 생성 */
fun generateQrBitmap(text: String, size: Int = 800): Bitmap {
    val hints = mapOf(
        EncodeHintType.CHARACTER_SET to "UTF-8",
        EncodeHintType.MARGIN        to 1
    )
    val bitMatrix = MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, size, size, hints)
    return BarcodeEncoder().createBitmap(bitMatrix)
}
