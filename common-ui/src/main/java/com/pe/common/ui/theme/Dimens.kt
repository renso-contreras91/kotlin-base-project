package com.pe.common.ui.theme

import androidx.compose.ui.unit.dp

/**
 * Sistema de dimensiones centralizado para la UI.
 *
 * Organizado en grupos semánticos para facilitar la búsqueda y mantener
 * consistencia visual a lo largo de la aplicación.
 *
 * Guía de uso rápido:
 * - Espaciado entre elementos  → [Spacing]
 * - Tamaños de íconos          → [Icon]
 * - Tamaños de componentes     → [Component]
 * - Radios de esquinas         → [Shape]
 * - Bordes y divisores         → [Stroke]
 * - Imágenes y multimedia      → [Media]
 * - Sombras / elevación        → [Elevation]
 * - Posicionamiento (offsets)  → [Offset]
 */
object Dimens {

    // ─────────────────────────────────────────────────────────────────────────
    // SPACING  —  Grid de 4dp
    // Usar en: padding, margin, Spacer, gap entre ítems de lista o fila.
    // Preferir valores de esta escala antes de hardcodear dp sueltos.
    // ─────────────────────────────────────────────────────────────────────────
    object Spacing {
        val xxs = 2.dp
        val xs = 4.dp
        val sm = 8.dp
        val md = 12.dp
        val lg = 16.dp
        val xl = 20.dp
        val xxl = 24.dp
        val xxxl = 28.dp
        val none = 0.dp
    }

    // ─────────────────────────────────────────────────────────────────────────
    // ICON SIZES
    // Usar en: Modifier.size(…) de Image / Icon composables.
    // ─────────────────────────────────────────────────────────────────────────
    object Icon {
        // — Dots & indicators ───────────
        val metaDot = 3.dp
        val dot = 10.dp

        // — Escala general (menor → mayor) ───────────────────────────────────
        val xxs = 16.dp
        val xs = 24.dp
        val sm = 32.dp
        val md = 44.dp
        val lg = 56.dp
        val xl = 72.dp

        // — Ilustraciones semánticas ──────────────────────────────────────────
        val close = 30.dp
        val update = 70.dp
        val warning = 80.dp
        val star = 100.dp
        val logo = 140.dp
        val circular = 70.dp
    }

    // ─────────────────────────────────────────────────────────────────────────
    // ELEVATION
    // Usar en: Modifier.shadow(…) o parámetro elevation de Card, Snackbar, etc.
    // ─────────────────────────────────────────────────────────────────────────
    object Elevation {
        val none = 0.dp
        val card = 3.dp
        val snackbar = 8.dp
        val dropdown = 15.dp
    }

    // ─────────────────────────────────────────────────────────────────────────
    // COMPONENT SIZES
    // Medidas fijas de componentes reutilizables.
    // ─────────────────────────────────────────────────────────────────────────
    object Component {
        // — Zero sizes (used to collapse/hide components programmatically) ────────
        val noneWidth = 0.dp
        val noneHeight = 0.dp

        // — Buttons ──────────────────────────────────────────────────────────
        val buttonHeight = 50.dp
        val cardActionButtonHeight = 40.dp
        val buttonCornerRadius = 30.dp
        val topBarActionWidth = 40.dp
        val topBarActionHeight = 48.dp

        // — Fields ───────────────────────────────────────────────────────────
        val fieldHeight = 56.dp

        // — Cards ────────────────────────────────────────────────────────────
        val cardHeight = 100.dp
        val cardOptionHeight = 50.dp
        val collectionCardHeight = 140.dp
        val sectionCardHeight = 80.dp

        // — Tabs & indicators ────────────────────────────────────────────────
        val tabIndicatorHeight = 5.dp

        // — Navigation drawer ────────────────────────────────────────────────
        val drawerWidth = 270.dp

        // — Dropdowns & autocomplete ─────────────────────────────────────────
        val dropdownWidth = 350.dp
        val dropdownHeight = 250.dp
        val dropdownMaxHeight = 200.dp
        val autoCompleteWidth = 280.dp
        val autoCompleteMaxHeight = 150.dp

        // — Rewards ──────────────────────────────────────────────────────────
        val rewardsItemHeight = 16.dp
        val rewardsPointsHeight = 24.dp

        // — Misc ─────────────────────────────────────────────────────────────
        val pagerMinHeight = 400.dp
        val headerHeight = 150.dp
        val codeRowHeight = 90.dp
        val gridCellMinSize = 55.dp
        val directionButtonPadding = 48.dp
        val actionCardHeight = 150.dp
        val collectionBadgeMaxWidth = 90.dp

        // — Heatmap ──────────────────────────────────────────────────────────
        val heatmapGap = 3.dp
        val heatmapCellRadiusSticker = 3.dp
        val heatmapCellRadiusCard = 2.dp
        val rangeBarWidth = 3.dp
        val rangeBarHeight = 32.dp

        // — Top App Bar ──────────────────────────────────────────────────────────
        val largeTopBarExpandedHeight = 96.dp
    }

    // ─────────────────────────────────────────────────────────────────────────
    // MEDIA  —  Imágenes y recursos visuales
    // ─────────────────────────────────────────────────────────────────────────
    object Media {
        val imagePreviewSize = 180.dp
        val collectionImageWidth = 100.dp
        val uploadedPhotoHeight = 130.dp
        val preGuideHeaderHeight = 100.dp
        val avatarSize = 96.dp
        val profilePhotoSize = 80.dp
    }

    // ─────────────────────────────────────────────────────────────────────────
    // STROKE & BORDER
    // Usar en: HorizontalDivider(thickness = …), border(), Canvas drawLine.
    // ─────────────────────────────────────────────────────────────────────────
    object Stroke {
        val thin = 0.5.dp
        val divider = 1.dp
        val figure = 2.dp
        val upload = 3.dp
        val circular = 6.dp
    }

    // ─────────────────────────────────────────────────────────────────────────
    // SHAPE  —  Radios de esquinas
    // Usar en: RoundedCornerShape(…) de Surface, Card, TextField, Dialog.
    // ─────────────────────────────────────────────────────────────────────────
    object Shape {
        val none = 0.dp
        val field = 8.dp
        val dialog = 10.dp
        val rounded = 12.dp
        val badge = 99.dp
    }

    // ─────────────────────────────────────────────────────────────────────────
    // OFFSET  —  Desplazamientos y posicionamiento absoluto
    // Usar en: Modifier.offset(x = …, y = …) para elementos superpuestos.
    // ─────────────────────────────────────────────────────────────────────────
    object Offset {
        val badgeX = 4.dp
        val badgeY = (-4).dp
        val tabY = (-3).dp
        val photoY = (-10).dp
        val progressY = (-80).dp
    }
}