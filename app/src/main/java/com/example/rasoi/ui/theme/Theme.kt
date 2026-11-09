package com.example.rasoi.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// A saffron / turmeric / cardamom palette rather than dynamic colour, so the
// brand stays recognisably "Indian kitchen" on every device.

private val LightColors = lightColorScheme(
    primary = Color(0xFF9B3B12),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFDBCB),
    onPrimaryContainer = Color(0xFF3A0A00),
    secondary = Color(0xFF76574A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFDBCB),
    onSecondaryContainer = Color(0xFF2C160D),
    tertiary = Color(0xFF5E6135),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE4E7AE),
    onTertiaryContainer = Color(0xFF1B1D00),
    background = Color(0xFFFFF8F5),
    onBackground = Color(0xFF231917),
    surface = Color(0xFFFFF8F5),
    onSurface = Color(0xFF231917),
    surfaceVariant = Color(0xFFF4DED5),
    onSurfaceVariant = Color(0xFF53433D),
    outline = Color(0xFF85736C),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB599),
    onPrimary = Color(0xFF5B1A00),
    primaryContainer = Color(0xFF7F2B05),
    onPrimaryContainer = Color(0xFFFFDBCB),
    secondary = Color(0xFFE6BEAF),
    onSecondary = Color(0xFF432A21),
    secondaryContainer = Color(0xFF5C4036),
    onSecondaryContainer = Color(0xFFFFDBCB),
    tertiary = Color(0xFFC8CA94),
    onTertiary = Color(0xFF31320B),
    tertiaryContainer = Color(0xFF47491F),
    onTertiaryContainer = Color(0xFFE4E7AE),
    background = Color(0xFF1A110F),
    onBackground = Color(0xFFF1DFD9),
    surface = Color(0xFF1A110F),
    onSurface = Color(0xFFF1DFD9),
    surfaceVariant = Color(0xFF53433D),
    onSurfaceVariant = Color(0xFFD8C2BA),
    outline = Color(0xFFA08C85),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)

@Composable
fun RasoiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
