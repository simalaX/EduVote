package com.simatra.eduvote.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ─── MUST Official Brand Colors ───────────────────────────────────────────────
// Extracted directly from student.must.ac.ke student portal
// Primary: MUST Green | Accent: MUST Gold

// ── MUST Green (backgrounds, surfaces, headers) ───────────────────────────────
val Navy        = Color(0xFF16A34A)   // MUST primary green — main background
val NavyMid     = Color(0xFF15803D)   // deeper green — bottom bars, nav
val NavyLight   = Color(0xFF166534)   // darkest green — dialogs, elevated cards

// ── MUST Gold (buttons, accents, highlights) ──────────────────────────────────
val Accent      = Color(0xFFF59E0B)   // MUST official gold — primary buttons
val AccentLight = Color(0xFFFBBF24)   // lighter gold — secondary highlights

// ── Semantic Colors ───────────────────────────────────────────────────────────
val GreenColor  = Color(0xFF4ADE80)   // light green — success / voted badges
val RedColor    = Color(0xFFEF4444)   // error / danger / delete
val BlueColor   = Color(0xFF60A5FA)   // info / registered

// ── Text & Surface ────────────────────────────────────────────────────────────
val WhiteColor  = Color(0xFFFFFFFF)   // primary text on green backgrounds
val MutedColor  = Color(0xFFBBF7D0)   // muted text — soft mint on green
val BorderColor = Color(0x33FFFFFF)   // subtle border rgba(255,255,255,0.20)
val CardColor   = Color(0x1AFFFFFF)   // card tint rgba(255,255,255,0.10)

// ─── Typography ───────────────────────────────────────────────────────────────
val EduVoteTypography = Typography(
    displayLarge   = TextStyle(fontWeight = FontWeight.Black,    fontSize = 36.sp, color = WhiteColor, letterSpacing = (-1).sp),
    displayMedium  = TextStyle(fontWeight = FontWeight.Bold,     fontSize = 28.sp, color = WhiteColor),
    headlineLarge  = TextStyle(fontWeight = FontWeight.Bold,     fontSize = 24.sp, color = WhiteColor),
    headlineMedium = TextStyle(fontWeight = FontWeight.Bold,     fontSize = 20.sp, color = WhiteColor),
    headlineSmall  = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 17.sp, color = WhiteColor),
    titleLarge     = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = WhiteColor),
    titleMedium    = TextStyle(fontWeight = FontWeight.Medium,   fontSize = 14.sp, color = WhiteColor),
    bodyLarge      = TextStyle(fontWeight = FontWeight.Normal,   fontSize = 16.sp, color = WhiteColor),
    bodyMedium     = TextStyle(fontWeight = FontWeight.Normal,   fontSize = 14.sp, color = WhiteColor),
    bodySmall      = TextStyle(fontWeight = FontWeight.Normal,   fontSize = 12.sp, color = MutedColor),
    labelLarge     = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp),
    labelSmall     = TextStyle(fontWeight = FontWeight.Medium,   fontSize = 11.sp, letterSpacing = 0.8.sp),
)

// ─── MUST Color Scheme ────────────────────────────────────────────────────────
private val EduVoteColorScheme = darkColorScheme(
    primary          = Accent,               // MUST Gold — buttons & CTAs
    onPrimary        = Color(0xFF1C1C1C),    // dark text on gold (matches portal Login button)
    primaryContainer = Color(0x1AF59E0B),    // gold tint
    secondary        = GreenColor,           // light green — secondary actions
    onSecondary      = Color(0xFF166534),    // dark green on light green
    tertiary         = BlueColor,
    background       = Navy,                 // MUST green background
    surface          = NavyMid,              // deeper green surfaces
    surfaceVariant   = NavyLight,            // darkest green — cards & dialogs
    onBackground     = WhiteColor,
    onSurface        = WhiteColor,
    onSurfaceVariant = MutedColor,
    error            = RedColor,
    outline          = BorderColor,
)

@Composable
fun EduVoteTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EduVoteColorScheme,
        typography  = EduVoteTypography,
        content     = content
    )
}