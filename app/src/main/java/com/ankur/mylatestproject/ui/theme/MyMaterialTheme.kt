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

    /* ---------- Primary actions ---------- */
    primary = Color(0xFF58A6FF),                 // Buttons, active checkbox, active toggle
    onPrimary = Color.Black,                     // Content on primary
    primaryContainer = Color(0xFF1F3A5F),         // FAB background
    onPrimaryContainer = Color(0xFFD6E4FF),

    /* ---------- Top Bar ---------- */
    surface = Color(0xFF121212),                  // Top bar background
    onSurface = Color(0xFFE6E6E6),                 // Top bar title
    onSurfaceVariant = Color(0xFFB3B3B3),          // Action icons

    /* ---------- Bottom Bar ---------- */
    surfaceContainer = Color(0xFF1C1C1C),          // Bottom bar background
    secondaryContainer = Color(0xFF2A3F5F),        // Selected item background
    onSecondaryContainer = Color(0xFFBBD7FF),      // Selected icon & text

    /* ---------- Central Content ---------- */
    background = Color.Black,                     // Screen background
    onBackground = Color(0xFFE6E6E6),              // Content over background
)



private val LightColorScheme = lightColorScheme(

    /* ---------- Primary actions ---------- */
    primary = Color(0xFF1E88E5),                   // Buttons, active checkbox, toggle
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD6E4FF),          // FAB background
    onPrimaryContainer = Color(0xFF001C3B),

    /* ---------- Top Bar ---------- */
    surface = Color(0xFFFFFFFF),                   // Top bar background
    onSurface = Color(0xFF1C1B1F),                  // Top bar title
    onSurfaceVariant = Color(0xFF6F6F6F),           // Action icons

    /* ---------- Bottom Bar ---------- */
    surfaceContainer = Color(0xFFF3F4F6),           // Bottom bar background
    secondaryContainer = Color(0xFFD6E4FF),         // Selected item background
    onSecondaryContainer = Color(0xFF1E3A5F),       // Selected icon & text

    /* ---------- Central Content ---------- */
    background = Color(0xFFFDFDFD),                 // Screen background
    onBackground = Color(0xFF1C1B1F),               // Content over background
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
        small = RoundedCornerShape(8.dp), //Chips
        medium = RoundedCornerShape(16.dp), // Cards
        extraLarge = RoundedCornerShape(42.dp) //bottom sheet,Dialoge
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
