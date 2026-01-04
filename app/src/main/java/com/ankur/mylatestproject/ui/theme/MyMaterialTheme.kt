package com.ankur.mylatestproject.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(

    /* ---------- Primary (Actions) ---------- */
    primary = Color(0xFF8B5E3C),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF5A3822),
    onPrimaryContainer = Color(0xFFFFEEDD),

    /* ---------- Secondary (Selection) ---------- */
    secondary = Color(0xFFFF9BB5),
    secondaryContainer = Color(0xFFFFC1D6),
    onSecondaryContainer = Color(0xFF3A1A22),

    /* ---------- Tertiary (Accents) ---------- */
    tertiary = Color(0xFFD4A373),
    tertiaryContainer = Color(0xFF6B4F2E),
    onTertiaryContainer = Color(0xFFFFEAD1),

    /* ---------- Top Bar ---------- */
    surface = Color(0xFF2E1A12),
    onSurface = Color(0xFFFFF2E6),
    onSurfaceVariant = Color(0xFFD7C2B8),

    /* ---------- Bottom Bar ---------- */
    surfaceContainer = Color(0xFFFFC1D6),

    /* ---------- Central Content ---------- */
    background = Color(0xFF1E1613),
    onBackground = Color(0xFFFFF2E6),
    surfaceVariant = Color(0xFF2A1F1B),
    outline = Color(0xFF8D6E63),
)





private val LightColorScheme = lightColorScheme(

    /* ---------- Primary (Main brand action) ---------- */
    primary = Color(0xFF6F3C2F),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFD8CC),
    onPrimaryContainer = Color(0xFF3B1A12),

    /* ---------- Secondary (Highlights / Selection) ---------- */
    secondary = Color(0xFFFF7F9C),
    secondaryContainer = Color(0xFF4CAF50),
    onSecondaryContainer = Color(0xFF4A1B2A),

    /* ---------- Tertiary (Accent / Offer / Badge) ---------- */
    tertiary = Color(0xFFB08968),
    tertiaryContainer = Color(0xFFFFE8CC),
    onTertiaryContainer = Color(0xFF4E342E),

    /* ---------- Top Bar ---------- */
    surface = Color(0xFF3E2723),
    onSurface = Color(0xFFFFF6EE),
    onSurfaceVariant = Color(0xFF6D4C41),

    /* ---------- Bottom Bar ---------- */
    surfaceContainer = Color(0xFFFFC1D6),

    /* ---------- Central Content ---------- */
    background = Color(0xFFFFF8F2),
    onBackground = Color(0xFF4A2C20),
    surfaceVariant = Color(0xFFFFEDE0),
    outline = Color(0xFF8D6E63),

)





@Composable
fun MyMaterialTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}





/*
---For Top Bar
--Surface - for topbar background
--OnSurface - for topbar content color
--OnSurfaceVariant - for action content icons color


---For Bottom Bar
--surfaceContainer - bottombar background color
--onSurfaceVariant - bottombar navigation icon and text color
--secondaryContainer - selected item background color
--onSecondaryContainer - selected icon color
--secondaryContainer - selected text color

---For Central Content
--background - for background color
--onBackground - for content over background

---Extra
--Primary - for button background ,active checkbox,active toggle
--onPrimary - for content over primary
--primaryContainer - for fab background

*/
