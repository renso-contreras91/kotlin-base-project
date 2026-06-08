package com.pe.common.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// ─────────────────────────────────────────────
// Paleta base
// ─────────────────────────────────────────────
val ColorPrimary = Color(0xFF3A7BD5)
val ColorPrimaryLight = Color(0xFF68A7FF)
val ColorPrimaryDark = Color(0xFF1A4E99)
val ColorAccent = Color(0xFF26C6DA)

// Semánticos
val ColorSuccess = Color(0xFFCDEEDC) // Verde pastel — fondos/contenedores de éxito
val ColorError = Color(0xFFFACDCF) // Rojo pastel — fondos/contenedores de error
val ColorInformative = Color(0xFFD3DEFF) // Azul pastel — fondos/contenedores informativos
val ColorAction = Color(0xFFFF9F43) // Naranja — acciones secundarias, advertencias
val ColorNotice = Color(0xFFFFF9C4) // Amarillo pastel — destacar sin alarmar
val ColorNoticeStrong = Color(0xFFF9E44A) // Amarillo medio — destacar con contraste moderado
val ColorDanger = Color(0xFFB71C1C) // Rojo sólido — texto/iconos de error sobre fondo claro
val ColorSuccessSolid = Color(0xFF43A047) // Verde sólido — texto/iconos de éxito sobre fondo claro
val ColorNoticeSolid = Color(0xFF3D3600)

// Sticker types
val ColorStickerBronze = Color(0xFF9C6B3C) // bronce real: marrón-dorado cálido, más luminoso
val ColorStickerSilver = Color(0xFFA8B8C8) // plata clara — azul frío, luminoso
val ColorStickerGolden = Color(0xFFF0B429) // oro luminoso, cálido, más brillante
val ColorStickerChrome = Color(0xFF546E7A)  // acero oscuro — industrial, Blue Grey 700
val ColorStickerHolo = Color(0xFFE040FB) // Magenta vibrante (Purple A200) — efecto prisma/arcoíris
val ColorStickerFoil = Color(0xFFB8A99A) // plata cálida — arena, sin cambio
val ColorStickerSpecial = Color(0xFFD81B60) // especial: rosa-fucsia intenso, categoría propia
val ColorStickerBuildable = Color(0xFF00897B) // armable: teal medio (Teal 600)
val ColorStickerDieCut = Color(0xFF43A047) // troquelado: verde puro (Green 600)
val ColorStickerScratch = Color(0xFFE65100) // scratch: naranja intenso — revelación/sorpresa
val ColorStickerFabric = Color(0xFF8D6E63) // fabric: marrón rosado cálido — material orgánico

// Collection type accents
val ColorCollectionTypeSticker = Color(0xFF7F77DD) // purple mid
val ColorCollectionTypeTap = Color(0xFF1D9E75) // teal mid
val ColorCollectionTypeCard = Color(0xFFBA7517) // amber mid

// ─────────────────────────────────────────────
// 🌞 Light Theme
// ─────────────────────────────────────────────
val LightColorScheme = lightColorScheme(
    primary = ColorPrimary,
    onPrimary = Color.White,
    secondary = ColorAccent,
    onSecondary = Color.White,
    tertiary = ColorPrimaryDark,
    onTertiary = Color.White,
    background = Color.White,
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFDFDFD),
    onSurface = Color(0xFF1C1B1F),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = ColorError,
    onErrorContainer = Color(0xFF410002),
    surfaceVariant = Color(0xFFE7E0EC),
    onSurfaceVariant = Color(0xFF49454F),
    outline = Color(0xFF79747E)
)

// ─────────────────────────────────────────────
// 🌙 Dark Theme
// ─────────────────────────────────────────────
val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8EC5FF),       // versión clara del azul — consistente con identidad
    onPrimary = Color(0xFF003063),
    secondary = ColorAccent,
    onSecondary = Color(0xFF003640),
    tertiary = ColorPrimaryLight,
    onTertiary = Color(0xFF003063),
    background = Color(0xFF121212),
    onBackground = Color(0xFFE6E1E5),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE6E1E5),
    error = Color(0xFFCF6679),
    onError = Color.Black,
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = Color(0xFFCAC4D0),
    outline = Color(0xFF938F99)
)