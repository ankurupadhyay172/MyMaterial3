package com.ankur.mylatestproject.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)


/*
headline*
App bars / dialogs

headlineLarge - for LargeTopAppBar title

Ex- LargeTopAppBar(
    title = { Text("Dashboard") } // headlineLarge
)


headlineMedium - for MediumTopAppBar title

Ex - MediumTopAppBar(
    title = { Text("Dashboard") } // headlineMedium
)

headlineSmall - for AlertDialog/DatePicker title

Ex- AlertDialog(
    title = { Text("Delete item?") } // headlineSmall
)


title*
Toolbars / lists / cards

titleLarge - for CenterAlignedTopAppBar/SmallTopAppBar title

Ex -
TopAppBar(
    title = { Text("Profile") } // titleLarge
)


titleMedium - for
-ListItem headline text
-NavigationDrawerItem label
-ExposedDropdownMenuBox selected item

Ex -
ListItem(
    headlineContent = { Text("Settings") } // titleMedium
)


titleSmall - for
-Card titles
-Section headers inside surfaces
-Dialog supporting titles


body*
Content / helpers

bodyLarge - Text/ListItem supporting text (1-line)

Ex -
Text("Main content") // bodyLarge

bodyMedium - Snackbar text/Dialog supporting text/ListItem supporting text (secondary)

Ex -
Snackbar {
    Text("Item saved") // bodyMedium
}

bodySmall - for
-TextField supporting / helper text
-Error messages
-Form hints

Ex -
TextField(
    value = "",
    onValueChange = {},
    supportingText = { Text("Required") } // bodySmall
)



label*
Buttons / nav / chips

labelLarge - Button text

Ex- Button(onClick = {}) {
    Text("Submit") // labelLarge
}

labelMedium - for
-Bottom Navigation (NavigationBar) labels
-Tab text
-NavigationRailItem labels

Ex -NavigationBarItem(
    label = { Text("Home") } // labelMedium
)

labelSmall - for
-Chip text
-Badge text
-Dense / compact labels

Ex- AssistChip(
    label = { Text("Filter") } // labelSmall
)


*/




