package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AlphaUiState
import com.example.model.SpendCategoryId
import com.example.model.SpendingCategory
import com.example.ui.theme.AlphaDarkBg
import com.example.ui.theme.AlphaInk
import com.example.ui.theme.AlphaLimeBadgeBg
import com.example.ui.theme.AlphaLimeDark
import com.example.ui.theme.AlphaSilver
import com.example.ui.theme.AlphaWhite
import com.example.ui.theme.ArchivoBlackFamily
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.viewmodel.AlphaBankingViewModel
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.sqrt

@Composable
fun SpendingAnalyticsScreen(
    uiState: AlphaUiState,
    onBackClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onSliceTap: (SpendCategoryId?) -> Unit,
    onCategoryRowClick: (SpendCategoryId) -> Unit,
    onViewActivityClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var playSweep by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { playSweep = true }

    val sweepProgress by animateFloatAsState(
        targetValue = if (playSweep) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = 140f
        ),
        label = "donut_sweep"
    )

    val selectedCat = uiState.selectedCategory?.let { id ->
        uiState.categories.find { it.id == id }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(AlphaDarkBg)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 520.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top bar: White circular back button, "Your Spending", white circular history button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(AlphaWhite)
                        .testTag("spending_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = AlphaInk,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Text(
                    text = "Your Spending",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 19.sp,
                    color = AlphaWhite,
                    letterSpacing = (-0.3).sp
                )

                IconButton(
                    onClick = onHistoryClick,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(AlphaWhite)
                        .testTag("spending_history_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.History,
                        contentDescription = stringResource(R.string.cd_history),
                        tint = AlphaInk,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            // Bold Segmented Donut Chart with Interactive Tap Selection
            val chartDesc = stringResource(R.string.cd_spending_donut)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.90f)
                    .aspectRatio(1f)
                    .semantics { contentDescription = chartDesc },
                contentAlignment = Alignment.Center
            ) {
                InteractiveSpendingDonut(
                    categories = uiState.categories,
                    selectedId = uiState.selectedCategory,
                    sweepProgress = sweepProgress,
                    onSegmentTap = onSliceTap,
                    modifier = Modifier.fillMaxSize()
                )

                // Center Total Readout
                AnimatedContent(
                    targetState = selectedCat,
                    transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(140)) },
                    label = "donut_center"
                ) { cat ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = cat?.id?.displayName ?: "Total",
                            fontFamily = PlusJakartaSansFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp,
                            color = AlphaSilver
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = AlphaBankingViewModel.formatCurrency(cat?.amount ?: uiState.spendingTotal),
                            fontFamily = ArchivoBlackFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = if (cat != null) 31.sp else 33.sp,
                            color = AlphaWhite,
                            letterSpacing = (-1.0).sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50.dp))
                                .background(AlphaLimeBadgeBg)
                                .padding(horizontal = 12.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = if (cat != null) {
                                    "${cat.percent}% of spend"
                                } else {
                                    "▲ ${uiState.spendingTrendPercent}%"
                                },
                                fontFamily = PlusJakartaSansFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.5.sp,
                                color = AlphaLimeDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Spending Category Rows
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                uiState.categories.forEach { category ->
                    SpendingCategoryRow(
                        category = category,
                        isSelected = uiState.selectedCategory == category.id,
                        onClick = { onCategoryRowClick(category.id) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Underlined "View activity details" footer CTA
            Text(
                text = "View activity details",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                color = AlphaWhite.copy(alpha = 0.85f),
                textDecoration = TextDecoration.Underline,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .testTag("view_activity_details_button")
                    .clickable(onClick = onViewActivityClick)
                    .padding(horizontal = 18.dp, vertical = 12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun InteractiveSpendingDonut(
    categories: List<SpendingCategory>,
    selectedId: SpendCategoryId?,
    sweepProgress: Float,
    onSegmentTap: (SpendCategoryId?) -> Unit,
    modifier: Modifier = Modifier
) {
    val totalWeight = remember(categories) {
        categories.sumOf { it.percent.toDouble() }.coerceAtLeast(1.0).toFloat()
    }
    // Reference starts with acid-lime Transport on top-right around -75 deg going clockwise
    val startOffsetDeg = -84f

    Canvas(
        modifier = modifier.pointerInput(categories, selectedId) {
            detectTapGestures { offset ->
                val cx = size.width / 2f
                val cy = size.height / 2f
                val dx = offset.x - cx
                val dy = offset.y - cy
                val dist = sqrt(dx * dx + dy * dy)
                val minDim = minOf(size.width, size.height).toFloat()
                val outerR = minDim * 0.50f
                val innerR = minDim * 0.28f
                if (dist in innerR..outerR) {
                    var angle = (atan2(dy, dx) * 180.0 / PI).toFloat()
                    var rel = (angle - startOffsetDeg) % 360f
                    if (rel < 0f) rel += 360f
                    var accum = 0f
                    var tapped: SpendCategoryId? = null
                    for (cat in categories) {
                        val sweep = (cat.percent / totalWeight) * 360f
                        if (rel in accum..(accum + sweep)) {
                            tapped = cat.id
                            break
                        }
                        accum += sweep
                    }
                    onSegmentTap(tapped)
                } else {
                    onSegmentTap(null)
                }
            }
        }
    ) {
        val baseStroke = size.minDimension * 0.145f
        val pad = baseStroke * 0.65f
        val arcSize = Size(size.width - pad * 2f, size.height - pad * 2f)
        val topLeft = Offset(pad, pad)

        var currentStart = startOffsetDeg
        categories.forEach { cat ->
            val rawSweep = (cat.percent / totalWeight) * 360f
            val isHighlighted = selectedId == cat.id
            val isDimmed = selectedId != null && !isHighlighted
            val strokeWidth = if (isHighlighted) baseStroke * 1.14f else baseStroke
            val alpha = if (isDimmed) 0.40f else 1f

            drawArc(
                color = cat.id.color.copy(alpha = alpha),
                startAngle = currentStart,
                sweepAngle = rawSweep * sweepProgress,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
            currentStart += rawSweep
        }
    }
}

@Composable
private fun SpendingCategoryRow(
    category: SpendingCategory,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bgColor = if (isSelected) Color(0xFF1F1F24) else Color.Transparent
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .testTag("category_row_${category.id.name.lowercase()}")
            .clickable(onClick = onClick)
            .padding(horizontal = 6.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(category.id.color),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = categoryIconFor(category.id),
                contentDescription = category.id.displayName,
                tint = AlphaInk,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = category.id.displayName,
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.5.sp,
            color = AlphaWhite,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = AlphaBankingViewModel.formatCurrency(category.amount),
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 15.5.sp,
            color = AlphaWhite
        )
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = "${category.percent}%",
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            color = AlphaSilver
        )
        Spacer(modifier = Modifier.width(4.dp))
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = AlphaSilver,
            modifier = Modifier.size(18.dp)
        )
    }
}

fun categoryIconFor(id: SpendCategoryId): ImageVector = when (id) {
    SpendCategoryId.TRANSPORT -> Icons.Rounded.DirectionsCar
    SpendCategoryId.FOOD -> Icons.Rounded.Restaurant
    SpendCategoryId.SHOPPING -> Icons.Rounded.ShoppingBag
    SpendCategoryId.TRAVEL -> Icons.Rounded.Flight
    SpendCategoryId.OTHER -> Icons.Rounded.MoreHoriz
}
