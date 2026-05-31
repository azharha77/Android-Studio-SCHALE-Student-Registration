package com.example.studentapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ShittimPrimary = Color(0xFF7EDCFF)
val ShittimSecondary = Color(0xFFB6F0FF)
val ShittimBackgroundTop = Color(0xFFB8E9FF)
val ShittimBackgroundBottom = Color(0xFFF8FBFF)
val ShittimCard = Color(0xCCFFFFFF)
val ShittimCardBorder = Color(0x66D9F4FF)
val ShittimText = Color(0xFF24435B)
val ShittimSubText = Color(0xFF6B8CA3)

@Composable
fun StudentTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = ShittimPrimary,
            secondary = ShittimSecondary,
            background = ShittimBackgroundBottom,
            surface = ShittimCard,
            onPrimary = Color.White,
            onBackground = ShittimText
        ),
        content = content
    )
}