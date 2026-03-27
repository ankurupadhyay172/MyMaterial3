package com.ankur.mylatestproject.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(

    primary = Color(0xFFFF5AA7),
    onPrimary = Color.Black,

    primaryContainer = Color(0xFF5A1E39),
    onPrimaryContainer = Color(0xFFFFD6E7),

    background = Color(0xFF2B0F18),   // Dark chocolate pink
    onBackground = Color(0xFFFFE4EC),

    surface = Color(0xFF3A1520),
    onSurface = Color(0xFFFFE4EC),

    surfaceContainer = Color(0xFF4A1C2B),

    secondaryContainer = Color(0xFF6E2E49),
    onSecondaryContainer = Color(0xFFFFD6E7),

    tertiary = Color(0xFFFFB74D),
    onTertiary = Color.Black
)



private val LightColorScheme = lightColorScheme(

    /* Brand */
    primary = Color(0xFFFF2D8F),       // Vibrant cake pink
    onPrimary = Color.White,

    primaryContainer = Color(0xFFFFC1DD),
    onPrimaryContainer = Color(0xFF3A0018),

    /* Background (Very visible change) */
    background = Color(0xFFFF4FA3),    // Soft strawberry milk background
    onBackground = Color(0xFFFFFFFF),

    /* Cards / surfaces */
    surface = Color(0xFFFFF0F5),       // Cream pink
    onSurface = Color(0xFF2B1A1F),

    surfaceContainer = Color(0xFFFFD6E5),

    /* Bottom navigation selected */
    secondaryContainer = Color(0xFFFF8FB8),
    onSecondaryContainer = Color(0xFF4A0026),

    /* Accent */
    tertiary = Color(0xFFFFB74D),      // Mango dessert accent
    onTertiary = Color.Black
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

    val MyShapes = Shapes(
        small = RoundedCornerShape(12.dp),   // Chips
        medium = RoundedCornerShape(20.dp),  // Cards
        large = RoundedCornerShape(28.dp),   // Dialogs
        extraLarge = RoundedCornerShape(40.dp) // Bottom sheets
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MyNewTypography,
        shapes = MyShapes,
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
