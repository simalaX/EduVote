package com.simatra.eduvote.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simatra.eduvote.ui.theme.*

// ─── Primary Button ───────────────────────────────────────────────────────────
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    icon: ImageVector? = null
) {
    Button(
        onClick = onClick,
        enabled = enabled && !isLoading,
        modifier = modifier.height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Accent,
            contentColor = Navy,
            disabledContainerColor = Accent.copy(alpha = 0.4f),
            disabledContentColor = Navy.copy(alpha = 0.5f)
        )
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                color = Navy,
                strokeWidth = 2.dp
            )
        } else {
            if (icon != null) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
            }
            Text(text, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

// ─── Secondary Button ─────────────────────────────────────────────────────────
@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = WhiteColor),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
        }
        Text(text, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
    }
}

// ─── Danger Button ────────────────────────────────────────────────────────────
@Composable
fun DangerButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = RedColor, contentColor = Color.White)
    ) {
        Text(text, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

// ─── Form Input ───────────────────────────────────────────────────────────────
@Composable
fun EduVoteTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    isPassword: Boolean = false,
    leadingIcon: ImageVector? = null,
    readOnly: Boolean = false,
    singleLine: Boolean = true
) {
    var passwordVisible by remember { mutableStateOf(false) }
    Column(modifier = modifier) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MutedColor,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, color = MutedColor, fontSize = 14.sp) },
            readOnly = readOnly,
            singleLine = singleLine,
            visualTransformation = if (isPassword && !passwordVisible)
                PasswordVisualTransformation() else VisualTransformation.None,
            leadingIcon = leadingIcon?.let {
                { Icon(it, contentDescription = null, tint = MutedColor, modifier = Modifier.size(18.dp)) }
            },
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = null,
                            tint = MutedColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            } else null,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = WhiteColor,
                unfocusedTextColor = WhiteColor,
                focusedBorderColor = Accent,
                unfocusedBorderColor = BorderColor,
                focusedContainerColor = Color(0x0DF0A500),
                unfocusedContainerColor = Color(0x0DFFFFFF),
                cursorColor = Accent
            )
        )
    }
}

// ─── Card Surface ─────────────────────────────────────────────────────────────
@Composable
fun EduVoteCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = CardColor,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            content = content
        )
    }
}

// ─── Alert Banner ─────────────────────────────────────────────────────────────
enum class AlertType { ERROR, SUCCESS, INFO, WARNING }

@Composable
fun AlertBanner(message: String, type: AlertType = AlertType.ERROR) {
    val (bg, border, textColor, icon) = when (type) {
        AlertType.ERROR   -> Quadruple(Color(0x26FF4D6D), Color(0x4DFF4D6D), Color(0xFFFF8FA3), "⚠️")
        AlertType.SUCCESS -> Quadruple(Color(0x1F00D97E), Color(0x4D00D97E), GreenColor, "✅")
        AlertType.INFO    -> Quadruple(Color(0x1F3A86FF), Color(0x4D3A86FF), Color(0xFF74B0FF), "ℹ️")
        AlertType.WARNING -> Quadruple(Color(0x1FF0A500), Color(0x4DF0A500), AccentLight, "⚡")
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(10.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 16.sp)
        Spacer(Modifier.width(8.dp))
        Text(message, color = textColor, fontSize = 13.sp, modifier = Modifier.weight(1f))
    }
}

// ─── Badge ────────────────────────────────────────────────────────────────────
enum class BadgeType { GREEN, YELLOW, BLUE, RED }

@Composable
fun EduVoteBadge(text: String, type: BadgeType = BadgeType.YELLOW) {
    val (bg, fg) = when (type) {
        BadgeType.GREEN  -> Color(0x2600D97E) to GreenColor
        BadgeType.YELLOW -> Color(0x26F0A500) to Accent
        BadgeType.BLUE   -> Color(0x263A86FF) to BlueColor
        BadgeType.RED    -> Color(0x26FF4D6D) to RedColor
    }
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(text, color = fg, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
    }
}

// ─── Progress Bar ─────────────────────────────────────────────────────────────
@Composable
fun EduVoteProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Int = 8,
    gradient: Boolean = true
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(600),
        label = "progress"
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height.dp)
            .clip(RoundedCornerShape(height.dp / 2))
            .background(Color(0x0FFFFFFF))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedProgress)
                .fillMaxHeight()
                .clip(RoundedCornerShape(height.dp / 2))
                .background(
                    if (gradient)
                        Brush.horizontalGradient(listOf(Accent, AccentLight))
                    else
                        Brush.horizontalGradient(listOf(BlueColor, Color(0xFF74B0FF)))
                )
        )
    }
}

// ─── Stats Card ───────────────────────────────────────────────────────────────
@Composable
fun StatCard(icon: String, value: String, label: String, color: Color = Accent, modifier: Modifier = Modifier) {
    EduVoteCard(modifier = modifier) {
        Text(icon, fontSize = 22.sp, modifier = Modifier.padding(bottom = 4.dp))
        Text(value, color = color, fontWeight = FontWeight.Black, fontSize = 22.sp)
        Text(label.uppercase(), color = MutedColor, fontSize = 10.sp, letterSpacing = 0.8.sp)
    }
}

// ─── Section Header ───────────────────────────────────────────────────────────
@Composable
fun SectionHeader(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.headlineMedium,
        color = WhiteColor,
        modifier = modifier
    )
}

// ─── Top App Bar ──────────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EduVoteTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    TopAppBar(
        title = { Text(title, fontWeight = FontWeight.Bold, fontSize = 17.sp) },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = WhiteColor)
                }
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Navy,
            titleContentColor = WhiteColor,
        )
    )
}

// ─── Pulsing Dot ─────────────────────────────────────────────────────────────
@Composable
fun PulsingDot(color: Color = GreenColor) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "alpha"
    )
    Box(
        modifier = Modifier
            .size(8.dp)
            .clip(CircleShape)
            .background(color.copy(alpha = alpha))
    )
}

// ─── Loading Screen ───────────────────────────────────────────────────────────
@Composable
fun LoadingScreen(message: String = "Loading…") {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = Accent, modifier = Modifier.size(40.dp))
            Spacer(Modifier.height(16.dp))
            Text(message, color = MutedColor)
        }
    }
}

// ─── Divider ─────────────────────────────────────────────────────────────────
@Composable
fun EduDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier,
        color = BorderColor,
        thickness = 1.dp
    )
}

// Helper data class
data class Quadruple<A,B,C,D>(val first: A, val second: B, val third: C, val fourth: D)
