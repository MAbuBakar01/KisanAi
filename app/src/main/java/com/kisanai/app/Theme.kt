package com.kisanai.app

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

object Design {
    val green = Color(0xFF2E7D32)
    val amber = Color(0xFFF9A825)
    val background = Color(0xFFF4F9F1)
    val ink = Color(0xFF1B1B1B)
    val error = Color(0xFFC62828)
    val border = Color(0xFFD8E5D5)
    val forest = Color(0xFF174C32)
    val leaf = Color(0xFF398B52)
    val gold = Color(0xFFFFD36D)
    val greenGradient = Brush.horizontalGradient(listOf(forest, leaf))
    val actionGradient = Brush.horizontalGradient(listOf(Color(0xFF206B3D), green))
    val amberGradient = Brush.horizontalGradient(listOf(gold, amber))
    val canvasGradient = Brush.verticalGradient(listOf(Color.White, background, Color(0xFFEEF5EB)))
    val pale = Color(0xFFE3F0DD)
    val muted = Color(0xFF4F6050)
    val radius = RoundedCornerShape(14.dp)
    val cardRadius = RoundedCornerShape(20.dp)
    val heroRadius = RoundedCornerShape(22.dp)
    val small = 8.dp
    val space = 16.dp
    val large = 24.dp
}
private fun type(family: FontFamily) = Typography(
    titleLarge = TextStyle(fontFamily = family, fontWeight = FontWeight.Bold, fontSize = 22.sp, letterSpacing = (-0.4).sp),
    titleMedium = TextStyle(fontFamily = family, fontWeight = FontWeight.Bold, fontSize = 17.sp, lineHeight = 23.sp),
    bodyLarge = TextStyle(fontFamily = family, fontSize = 16.sp),
    bodyMedium = TextStyle(fontFamily = family, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontFamily = family, fontSize = 12.sp, lineHeight = 18.sp),
    labelLarge = TextStyle(fontFamily = family, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
)
@Composable fun KisanTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val family = remember(context) {
        val regular = "fonts/noto_sans_regular.ttf"; val bold = "fonts/noto_sans_bold.ttf"
        runCatching {
            context.assets.open(regular).use { }; context.assets.open(bold).use { }
            android.graphics.Typeface.createFromAsset(context.assets, regular)
            android.graphics.Typeface.createFromAsset(context.assets, bold)
            FontFamily(Font(path=regular, assetManager=context.assets, weight=FontWeight.Normal), Font(path=bold, assetManager=context.assets, weight=FontWeight.Bold))
        }.getOrDefault(FontFamily.SansSerif)
    }
    MaterialTheme(
    colorScheme = lightColorScheme(primary = Design.green, onPrimary = Color.White, secondary = Design.amber,
        onSecondary = Design.ink, background = Design.background, onBackground = Design.ink,
        surface = Color.White, onSurface = Design.ink, surfaceVariant = Design.pale,
        onSurfaceVariant = Design.muted, error = Design.error, outline = Design.border),
    typography = type(family), shapes = Shapes(small = Design.radius, medium = Design.radius, large = Design.radius), content = content
)
}
