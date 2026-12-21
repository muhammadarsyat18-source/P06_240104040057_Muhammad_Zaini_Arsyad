package id.antasari.p06.wargahub.ui.theme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
private val Light = lightColorScheme(
    primary=Color(0xFF354BBD), onPrimary=Color.White,
    primaryContainer=Color(0xFFE1E6FF), onPrimaryContainer=Color(0xFF192966),
    secondary=Color(0xFF4E5674), secondaryContainer=Color(0xFFDDE3FF),
    onSecondaryContainer=Color(0xFF14204C),
    background=Color(0xFFF6F7FD), surface=Color(0xFFF6F7FD),
    surfaceVariant=Color(0xFFE5E9F7), onSurface=Color(0xFF141B35),
    onSurfaceVariant=Color(0xFF4B5067), outline=Color(0xFF757D98),
    surfaceContainerLowest=Color.White, surfaceContainerLow=Color(0xFFFFFFFF),
    surfaceContainer=Color(0xFFFFFFFF), surfaceContainerHigh=Color(0xFFEBEEFC),
    surfaceContainerHighest=Color(0xFFE1E6F3)
)
private val Dark = darkColorScheme(
    primary=Color(0xFFBCC6FF), onPrimary=Color(0xFF112582),
    primaryContainer=Color(0xFF324493), onPrimaryContainer=Color(0xFFE1E6FF),
    secondary=Color(0xFFFFD581), secondaryContainer=Color(0xFF523E0D),
    onSecondaryContainer=Color(0xFFFFE8B8),
    background=Color(0xFF101325), surface=Color(0xFF101325),
    surfaceVariant=Color(0xFF363B51), onSurface=Color(0xFFECEEFF),
    onSurfaceVariant=Color(0xFFC4C7DE), outline=Color(0xFF9096B1),
    surfaceContainerLowest=Color(0xFF0F1120), surfaceContainerLow=Color(0xFF1C2138),
    surfaceContainer=Color(0xFF21273E), surfaceContainerHigh=Color(0xFF2B314A),
    surfaceContainerHighest=Color(0xFF31374D)
)
private val AppType = Typography(
    headlineLarge=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.Bold, fontSize=32.sp, lineHeight=40.sp),
    titleLarge=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.Bold, fontSize=24.sp, lineHeight=32.sp),
    titleMedium=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.SemiBold, fontSize=18.sp, lineHeight=26.sp),
    bodyLarge=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.Normal, fontSize=16.sp, lineHeight=24.sp),
    labelLarge=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.SemiBold, fontSize=16.sp, lineHeight=22.sp)
)
@Composable
fun WargaTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme=if (dark) Dark else Light, typography=AppType,
        shapes=Shapes(small=RoundedCornerShape(8.dp), medium=RoundedCornerShape(12.dp),
            large=RoundedCornerShape(16.dp)), content=content)
}
