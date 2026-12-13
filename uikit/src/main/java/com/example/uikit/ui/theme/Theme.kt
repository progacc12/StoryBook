package com.example.uikit.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R


@Immutable
data class MainTheme(
    val colorScheme: ColorScheme = lightColorScheme(
        primary = Color(0xFFFA5075),
        secondary = Color(0xFFFF6978)
    ),
    val shapes: Shapes = Shapes(
        small = RoundedCornerShape(10.dp),
        extraLarge = CircleShape
    ),
    val typography: Typography = Typography(
        displayLarge = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            fontFamily = appFont
        ),
        displayMedium = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            fontFamily = appFont
        ),
        displaySmall = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            fontFamily = appFont
        ),
        titleLarge = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            fontFamily = appFont
        ),
        titleMedium = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 8.sp,
            fontFamily = appFont
        ),
        titleSmall = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 6.sp,
            fontFamily = appFont
        ),
        bodyLarge = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            fontFamily = appFont
        ),
        bodyMedium = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            fontFamily = appFont
        ),
        bodySmall = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            fontFamily = appFont
        ),
        labelLarge = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Normal,
            fontSize = 10.sp,
            fontFamily = appFont
        ),
        labelMedium = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Normal,
            fontSize = 8.sp,
            fontFamily = appFont
        ),
        labelSmall = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Normal,
            fontSize = 6.sp,
            fontFamily = appFont
        )
    )
)

val appGradient: Brush = Brush.linearGradient(
    listOf(
        Color(0xFFFF6480),
        Color(0xFFF22E63)
    )
)

val appFont: FontFamily = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_bold, FontWeight.Bold)
)

@Composable
fun AppTheme(
    mainTheme: MainTheme = MainTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = mainTheme.colorScheme,
        shapes = mainTheme.shapes,
        typography = mainTheme.typography,
        content = content
    )
}
