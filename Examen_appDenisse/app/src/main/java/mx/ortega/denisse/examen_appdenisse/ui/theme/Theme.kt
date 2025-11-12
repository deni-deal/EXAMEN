package mx.ortega.denisse.examen_appdenisse.ui.theme

import android.app.Activity
import mx.ortega.denisse.examen_appdenisse.ui.theme.*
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


// --- Definiciones de Color Scheme adaptadas ---

// Esquema de color oscuro (DarkColorScheme)
// Usaremos DarkGray como color primario para el tema oscuro y White para el texto/UI
private val DarkColorScheme = darkColorScheme(
    primary = DarkGray,
    onPrimary = White,
    secondary = DarkGray, // Puedes ajustar esto según el color de acento en modo oscuro
    tertiary = DarkGray,
    error = ErrorRed,
    background = Color(0xFF121212), // Un negro profundo estándar para modo oscuro
    surface = DarkGray,
    onSurface = White
)

// Esquema de color claro (LightColorScheme)
// Usa los colores que definiste: PrimaryBlue, White, ErrorRed, DarkGray
private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue, // Color principal para botones/UI
    onPrimary = White,     // Color del texto/iconos sobre Primary
    secondary = PrimaryBlue, // Color secundario (ajustable)
    tertiary = PrimaryBlue,
    error = ErrorRed,      // ¡Importante para las validaciones!
    background = White,    // Fondo principal de la aplicación
    surface = White,       // Fondo de tarjetas/elementos elevadas
    onSurface = DarkGray   // Color del texto/iconos sobre Surface
)

// --- Composable del Tema adaptado ---

@Composable
fun Examen_appDenisseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Lógica para color dinámico (Android 12+)
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            // Nota: El color dinámico intenta extraer colores del fondo de pantalla.
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        // Si no hay color dinámico, usa nuestros esquemas fijos
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Material Theme aplicado
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Asumo que tienes una definición de Typography
        content = content
    )
}