package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.AlphaCardChipBg
import com.example.ui.theme.AlphaCardChipLine
import com.example.ui.theme.AlphaInk
import com.example.ui.theme.AlphaLime
import com.example.ui.theme.AlphaPurple
import com.example.ui.theme.AlphaScriptStyle
import com.example.ui.theme.AlphaWhite
import com.example.ui.theme.ArchivoBlackFamily
import com.example.ui.theme.PlusJakartaSansFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Reusable Coil loader for local generated collage drawables with preview fallback.
 */
@Composable
fun CollageAssetImage(
    @DrawableRes drawableRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(drawableRes)
    } else {
        null
    }
    AsyncImage(
        model = drawableRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}

/**
 * Jagged torn tape edge shape (vertical torn teeth on left/right edges).
 */
class TornTapeShape(private val jagPx: Float = 9f, private val teeth: Int = 7) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path()
        val w = size.width
        val h = size.height
        val step = h / teeth

        path.moveTo(jagPx * 0.4f, 0f)
        path.lineTo(w - jagPx * 0.3f, 0f)
        for (i in 0 until teeth) {
            val midY = step * (i + 0.5f)
            val endY = step * (i + 1f)
            path.lineTo(w - if (i % 2 == 0) jagPx else 0f, midY)
            path.lineTo(w - if (i % 2 == 0) 0f else jagPx * 0.6f, endY)
        }
        path.lineTo(jagPx * 0.5f, h)
        for (i in teeth downTo 1) {
            val midY = step * (i - 0.5f)
            val endY = step * (i - 1f)
            path.lineTo(if (i % 2 == 0) jagPx else 0f, midY)
            path.lineTo(if (i % 2 == 0) 0f else jagPx * 0.6f, endY)
        }
        path.close()
        return Outline.Generic(path)
    }
}

/**
 * Organic torn black paper sticker shape used for "SMALL STEPS BIG FREEDOM".
 */
class TornPaperShape : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.04f, h * 0.07f)
            lineTo(w * 0.25f, h * 0.02f)
            lineTo(w * 0.52f, h * 0.05f)
            lineTo(w * 0.78f, h * 0.01f)
            lineTo(w * 0.96f, h * 0.06f)
            lineTo(w * 0.99f, h * 0.28f)
            lineTo(w * 0.96f, h * 0.52f)
            lineTo(w * 0.99f, h * 0.77f)
            lineTo(w * 0.94f, h * 0.95f)
            lineTo(w * 0.72f, h * 0.99f)
            lineTo(w * 0.45f, h * 0.95f)
            lineTo(w * 0.18f, h * 0.99f)
            lineTo(w * 0.03f, h * 0.92f)
            lineTo(w * 0.01f, h * 0.66f)
            lineTo(w * 0.04f, h * 0.39f)
            close()
        }
        return Outline.Generic(path)
    }
}

/**
 * EMV metallic debit card chip drawn cleanly in Compose Canvas.
 */
@Composable
fun CardEmvChip(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .size(width = 40.dp, height = 30.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(AlphaCardChipBg)
            .border(1.dp, AlphaCardChipLine.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
    ) {
        val s = Stroke(width = 2.4f, cap = StrokeCap.Round)
        drawLine(AlphaCardChipLine, Offset(0f, size.height * 0.36f), Offset(size.width * 0.34f, size.height * 0.36f), 2.2f)
        drawLine(AlphaCardChipLine, Offset(0f, size.height * 0.64f), Offset(size.width * 0.34f, size.height * 0.64f), 2.2f)
        drawLine(AlphaCardChipLine, Offset(size.width * 0.66f, size.height * 0.36f), Offset(size.width, size.height * 0.36f), 2.2f)
        drawLine(AlphaCardChipLine, Offset(size.width * 0.66f, size.height * 0.64f), Offset(size.width, size.height * 0.64f), 2.2f)
        drawLine(AlphaCardChipLine, Offset(size.width * 0.34f, 0f), Offset(size.width * 0.34f, size.height), 2.2f)
        drawLine(AlphaCardChipLine, Offset(size.width * 0.66f, 0f), Offset(size.width * 0.66f, size.height), 2.2f)
        drawArc(
            color = AlphaCardChipLine,
            startAngle = 210f,
            sweepAngle = 120f,
            useCenter = false,
            topLeft = Offset(size.width * 0.34f, size.height * 0.25f),
            size = Size(size.width * 0.32f, size.height * 0.5f),
            style = s
        )
    }
}

/**
 * Hand-drawn style 3-point crown doodle (black on tape sticker, lime on cool cat).
 */
@Composable
fun HandDrawnCrown(
    color: Color,
    modifier: Modifier = Modifier,
    filled: Boolean = false
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.14f, h * 0.84f)
            lineTo(w * 0.08f, h * 0.24f)
            lineTo(w * 0.34f, h * 0.54f)
            lineTo(w * 0.50f, h * 0.12f)
            lineTo(w * 0.66f, h * 0.54f)
            lineTo(w * 0.92f, h * 0.26f)
            lineTo(w * 0.86f, h * 0.84f)
            close()
        }
        if (filled) {
            drawPath(path, color = color.copy(alpha = 0.22f))
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(width = w * 0.095f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        drawLine(
            color = color,
            start = Offset(w * 0.18f, h * 0.96f),
            end = Offset(w * 0.82f, h * 0.96f),
            strokeWidth = w * 0.085f,
            cap = StrokeCap.Round
        )
    }
}

/**
 * Pair of expressive zine spark hash marks (`\\` or `//`).
 */
@Composable
fun DoodleSparks(
    color: Color,
    modifier: Modifier = Modifier,
    lineCount: Int = 3
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = (w.coerceAtLeast(h) * 0.11f).coerceIn(3f, 7f)
        if (lineCount >= 1) {
            drawLine(color, Offset(w * 0.12f, h * 0.78f), Offset(w * 0.42f, h * 0.12f), stroke, StrokeCap.Round)
        }
        if (lineCount >= 2) {
            drawLine(color, Offset(w * 0.42f, h * 0.88f), Offset(w * 0.88f, h * 0.34f), stroke, StrokeCap.Round)
        }
        if (lineCount >= 3) {
            drawLine(color, Offset(w * 0.56f, h * 0.94f), Offset(w * 0.96f, h * 0.74f), stroke, StrokeCap.Round)
        }
    }
}

/**
 * Purple jagged starburst placed behind stacked coins on the "Buy Crypto" card.
 */
@Composable
fun StarburstBadge(
    color: Color,
    modifier: Modifier = Modifier,
    points: Int = 11
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val outerR = size.minDimension * 0.50f
        val innerR = size.minDimension * 0.31f
        val path = Path()
        val total = points * 2
        for (i in 0 until total) {
            val angle = (i * PI / points) - (PI / 2.0)
            val r = if (i % 2 == 0) outerR * (0.9f + (i % 3) * 0.05f) else innerR
            val x = cx + (r * cos(angle)).toFloat()
            val y = cy + (r * sin(angle)).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        drawPath(path, color = color)
    }
}

/**
 * Interactive white circular smiley sticker that wobbles playfully when tapped.
 */
@Composable
fun SmileySticker(
    modifier: Modifier = Modifier,
    size: Dp = 54.dp,
    onTap: (() -> Unit)? = null
) {
    var targetSpin by remember { mutableFloatStateOf(0f) }
    val wobble by animateFloatAsState(
        targetValue = targetSpin,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "smiley_wobble"
    )

    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer { rotationZ = 10f + wobble }
            .shadow(4.dp, CircleShape, ambientColor = AlphaInk.copy(alpha = 0.25f))
            .clip(CircleShape)
            .background(AlphaWhite.copy(alpha = 0.96f))
            .then(
                if (onTap != null) {
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        targetSpin += 24f
                        onTap()
                    }
                } else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.68f)) {
            val w = this.size.width
            val h = this.size.height
            val stroke = w * 0.088f
            // Left tilted eye
            drawLine(AlphaInk, Offset(w * 0.29f, h * 0.19f), Offset(w * 0.34f, h * 0.42f), stroke, StrokeCap.Round)
            // Right tilted eye
            drawLine(AlphaInk, Offset(w * 0.61f, h * 0.16f), Offset(w * 0.66f, h * 0.39f), stroke, StrokeCap.Round)
            // Wide playful grin
            val rect = Rect(w * 0.12f, h * 0.18f, w * 0.88f, h * 0.88f)
            drawArc(
                color = AlphaInk,
                startAngle = 14f,
                sweepAngle = 146f,
                useCenter = false,
                topLeft = rect.topLeft,
                size = rect.size,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
    }
}

/**
 * Purple torn tape sticker reading "MONEY FOR A COOLER YOU" + crown doodle.
 */
@Composable
fun MoneyCoolerSticker(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .rotate(-12f)
            .shadow(5.dp, TornTapeShape(), ambientColor = AlphaInk.copy(alpha = 0.25f))
            .clip(TornTapeShape(jagPx = 8f, teeth = 7))
            .background(AlphaPurple)
            .padding(horizontal = 11.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Column {
            Text(
                text = "MONEY",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Black,
                fontSize = 11.sp,
                lineHeight = 11.5.sp,
                color = AlphaInk,
                letterSpacing = (-0.2).sp
            )
            Text(
                text = "FOR A",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Black,
                fontSize = 11.sp,
                lineHeight = 11.5.sp,
                color = AlphaInk,
                letterSpacing = (-0.2).sp
            )
            Text(
                text = "COOLER",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Black,
                fontSize = 11.sp,
                lineHeight = 11.5.sp,
                color = AlphaInk,
                letterSpacing = (-0.2).sp
            )
            Text(
                text = "YOU",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Black,
                fontSize = 11.sp,
                lineHeight = 11.5.sp,
                color = AlphaInk,
                letterSpacing = (-0.2).sp
            )
        }
        HandDrawnCrown(
            color = AlphaInk,
            modifier = Modifier
                .size(22.dp)
                .offset(y = (-6).dp)
                .rotate(8f)
        )
    }
}

/**
 * Purple torn tape sticker reading "MONEY MEETS PEOPLE" + tiny smiley doodle.
 */
@Composable
fun MoneyMeetsPeopleSticker(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .rotate(9f)
            .shadow(4.dp, TornTapeShape(), ambientColor = AlphaInk.copy(alpha = 0.25f))
            .clip(TornTapeShape(jagPx = 9f, teeth = 8))
            .background(AlphaPurple)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "MONEY",
                    fontFamily = ArchivoBlackFamily,
                    fontSize = 12.sp,
                    lineHeight = 13.sp,
                    color = AlphaInk,
                    letterSpacing = (-0.3).sp
                )
                Spacer(modifier = Modifier.width(3.dp))
                Canvas(modifier = Modifier.size(13.dp)) {
                    drawCircle(AlphaInk, style = Stroke(width = 2.2f))
                    drawCircle(AlphaInk, radius = 1.3f, center = Offset(size.width * 0.35f, size.height * 0.38f))
                    drawCircle(AlphaInk, radius = 1.3f, center = Offset(size.width * 0.65f, size.height * 0.38f))
                    drawArc(
                        AlphaInk,
                        20f,
                        140f,
                        false,
                        topLeft = Offset(size.width * 0.25f, size.height * 0.32f),
                        size = Size(size.width * 0.5f, size.height * 0.42f),
                        style = Stroke(width = 2f, cap = StrokeCap.Round)
                    )
                }
            }
            Text(
                text = "MEETS",
                fontFamily = ArchivoBlackFamily,
                fontSize = 12.sp,
                lineHeight = 13.sp,
                color = AlphaInk,
                letterSpacing = (-0.3).sp
            )
            Text(
                text = "PEOPLE",
                fontFamily = ArchivoBlackFamily,
                fontSize = 12.sp,
                lineHeight = 13.sp,
                color = AlphaInk,
                letterSpacing = (-0.3).sp
            )
        }
    }
}

/**
 * Dark torn-paper sticker "SMALL STEPS BIG FREEDOM" with lime spark doodles.
 */
@Composable
fun SmallStepsSticker(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .rotate(-6f)
            .shadow(4.dp, TornPaperShape(), ambientColor = AlphaInk.copy(alpha = 0.22f))
            .clip(TornPaperShape())
            .background(Color(0xFF171717))
            .clickable(onClick = onClick)
            .padding(horizontal = 13.dp, vertical = 10.dp)
    ) {
        Column {
            Text(
                text = "SMALL",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 11.5.sp,
                lineHeight = 13.sp,
                color = AlphaWhite,
                letterSpacing = 0.2.sp
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "STEPS",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 11.5.sp,
                    lineHeight = 13.sp,
                    color = AlphaWhite,
                    letterSpacing = 0.2.sp
                )
                Spacer(modifier = Modifier.width(3.dp))
                DoodleSparks(
                    color = AlphaLime,
                    lineCount = 3,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = "BIG",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 11.5.sp,
                lineHeight = 13.sp,
                color = AlphaWhite,
                letterSpacing = 0.2.sp
            )
            Text(
                text = "FREEDOM",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 11.5.sp,
                lineHeight = 13.sp,
                color = AlphaWhite,
                letterSpacing = 0.2.sp
            )
        }
    }
}

/**
 * Hand-circled "Top up" doodle badge on the Deposit card.
 */
@Composable
fun TopUpCircledDoodle(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .rotate(-6f)
            .padding(2.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            drawOval(
                color = AlphaInk,
                style = Stroke(width = 2.6f, cap = StrokeCap.Round)
            )
        }
        Text(
            text = "Top up",
            style = AlphaScriptStyle.copy(
                fontSize = 13.5.sp,
                color = AlphaInk,
                lineHeight = 14.sp
            ),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

/**
 * Floating BTC/ETH mini swap cards + central lime swap badge for the Swap card.
 */
@Composable
fun FloatingSwapMiniCards(modifier: Modifier = Modifier) {
    Box(modifier = modifier.width(122.dp).height(94.dp)) {
        // BTC tilted top-left pill
        Row(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 2.dp, y = (-4).dp)
                .rotate(-8f)
                .shadow(4.dp, RoundedCornerShape(10.dp), ambientColor = AlphaInk.copy(alpha = 0.22f))
                .clip(RoundedCornerShape(10.dp))
                .background(AlphaWhite)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = "₿",
                fontFamily = ArchivoBlackFamily,
                fontSize = 14.sp,
                color = AlphaInk
            )
            Text(
                text = "BTC",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = AlphaInk
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = AlphaInk.copy(alpha = 0.65f),
                modifier = Modifier.size(11.dp)
            )
        }

        // ETH tilted bottom-right pill
        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-2).dp, y = 4.dp)
                .rotate(-6f)
                .shadow(4.dp, RoundedCornerShape(10.dp), ambientColor = AlphaInk.copy(alpha = 0.22f))
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFFD8ABFF))
                .border(1.dp, AlphaWhite.copy(alpha = 0.6f), RoundedCornerShape(10.dp))
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            // Simple diamond glyph for ETH
            Canvas(modifier = Modifier.size(12.dp, 15.dp)) {
                val p = Path().apply {
                    moveTo(size.width / 2f, 0f)
                    lineTo(size.width, size.height * 0.52f)
                    lineTo(size.width / 2f, size.height)
                    lineTo(0f, size.height * 0.52f)
                    close()
                }
                drawPath(p, color = AlphaInk)
            }
            Text(
                text = "ETH",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = AlphaInk
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = AlphaInk.copy(alpha = 0.65f),
                modifier = Modifier
                    .size(11.dp)
                    .rotate(180f)
            )
        }

        // Center acid-lime circular swap badge
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(x = (-2).dp, y = 1.dp)
                .size(28.dp)
                .shadow(4.dp, CircleShape)
                .clip(CircleShape)
                .background(AlphaLime)
                .border(1.5.dp, AlphaInk.copy(alpha = 0.12f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.SwapHoriz,
                contentDescription = null,
                tint = AlphaInk,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * Hand-drawn stacked coins doodle + dollar coin for "START YOUR JOURNEY".
 */
@Composable
fun CoinStackDoodle(
    color: Color = AlphaWhite,
    accentColor: Color = AlphaLime,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(44.dp, 36.dp)) {
        val s = Stroke(width = 2.6f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        // Left coin stack (3 discs)
        for (i in 0..2) {
            val y = size.height * (0.28f + i * 0.19f)
            drawOval(color = color, topLeft = Offset(size.width * 0.08f, y), size = Size(size.width * 0.42f, size.height * 0.22f), style = s)
        }
        // Front tilted dollar coin
        drawCircle(
            color = Color(0xFF141414),
            radius = size.height * 0.28f,
            center = Offset(size.width * 0.66f, size.height * 0.62f)
        )
        drawCircle(
            color = color,
            radius = size.height * 0.28f,
            center = Offset(size.width * 0.66f, size.height * 0.62f),
            style = s
        )
        // Tiny $ glyph
        drawLine(color, Offset(size.width * 0.66f, size.height * 0.44f), Offset(size.width * 0.66f, size.height * 0.80f), 2.2f, StrokeCap.Round)
        drawArc(color, 130f, 190f, false, Offset(size.width * 0.58f, size.height * 0.48f), Size(size.width * 0.15f, size.height * 0.15f), style = Stroke(2.2f))
        drawArc(color, -50f, 190f, false, Offset(size.width * 0.58f, size.height * 0.60f), Size(size.width * 0.15f, size.height * 0.15f), style = Stroke(2.2f))
        // Lime spark rays above
        drawLine(accentColor, Offset(size.width * 0.14f, size.height * 0.16f), Offset(size.width * 0.02f, size.height * 0.06f), 2.6f, StrokeCap.Round)
        drawLine(accentColor, Offset(size.width * 0.30f, size.height * 0.11f), Offset(size.width * 0.28f, 0f), 2.6f, StrokeCap.Round)
        drawLine(accentColor, Offset(size.width * 0.48f, size.height * 0.15f), Offset(size.width * 0.56f, size.height * 0.04f), 2.6f, StrokeCap.Round)
    }
}

/**
 * Hand-drawn right arrow doodle next to "START YOUR JOURNEY".
 */
@Composable
fun HandDrawnArrowDoodle(
    color: Color = AlphaWhite,
    accentColor: Color = AlphaLime,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(58.dp, 24.dp)) {
        val path = Path().apply {
            moveTo(0f, size.height * 0.56f)
            quadraticTo(size.width * 0.45f, size.height * 0.42f, size.width * 0.88f, size.height * 0.50f)
        }
        drawPath(path, color = color, style = Stroke(width = 3.2f, cap = StrokeCap.Round))
        drawLine(color, Offset(size.width * 0.72f, size.height * 0.22f), Offset(size.width * 0.90f, size.height * 0.50f), 3.2f, StrokeCap.Round)
        drawLine(color, Offset(size.width * 0.70f, size.height * 0.78f), Offset(size.width * 0.90f, size.height * 0.50f), 3.2f, StrokeCap.Round)
        // Two lime spark dashes near tip
        drawLine(accentColor, Offset(size.width * 0.84f, size.height * 0.08f), Offset(size.width * 0.94f, size.height * 0.02f), 2.6f, StrokeCap.Round)
        drawLine(accentColor, Offset(size.width * 0.92f, size.height * 0.84f), Offset(size.width, size.height * 0.92f), 2.6f, StrokeCap.Round)
    }
}

@Composable
fun ZinePillToast(
    message: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .shadow(10.dp, RoundedCornerShape(50.dp))
            .clip(RoundedCornerShape(50.dp))
            .background(AlphaInk)
            .border(1.5.dp, AlphaLime, RoundedCornerShape(50.dp))
            .padding(horizontal = 18.dp, vertical = 11.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 13.5.sp,
            color = AlphaLime,
            textAlign = TextAlign.Center
        )
    }
}
