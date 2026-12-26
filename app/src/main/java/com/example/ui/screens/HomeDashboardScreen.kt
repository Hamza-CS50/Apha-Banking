package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AlphaUiState
import com.example.ui.components.AlphaHeroCard
import com.example.ui.components.CollageAssetImage
import com.example.ui.components.DoodleSparks
import com.example.ui.components.HandDrawnCrown
import com.example.ui.components.SmallStepsSticker
import com.example.ui.theme.AlphaInk
import com.example.ui.theme.AlphaInkMuted
import com.example.ui.theme.AlphaLightBg
import com.example.ui.theme.AlphaLime
import com.example.ui.theme.AlphaPurple
import com.example.ui.theme.AlphaWhite
import com.example.ui.theme.ArchivoBlackFamily
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.viewmodel.AlphaBankingViewModel
import java.util.Locale

@Composable
fun HomeDashboardScreen(
    uiState: AlphaUiState,
    onAvatarClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onMenuClick: () -> Unit,
    onToggleBalanceVisibility: () -> Unit,
    onToggleCardFreeze: () -> Unit,
    onCopyCardNumber: () -> Unit,
    onSmileyTap: () -> Unit,
    onOpenSpendingClick: () -> Unit,
    onReceiveClick: () -> Unit,
    onSendClick: () -> Unit,
    onSwapClick: () -> Unit,
    onEarnMoreClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (wholePart, centsPart) = remember(uiState.balance) {
        AlphaBankingViewModel.splitCurrency(uiState.balance)
    }
    val rewardsWhole = remember(uiState.earnedRewards) {
        String.format(Locale.US, "$%,.0f", uiState.earnedRewards)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(AlphaLightBg)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 520.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Top Bar: Avatar on left, Notification Bell (with purple dot) + Menu on right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .shadow(4.dp, CircleShape, ambientColor = AlphaInk.copy(alpha = 0.16f))
                        .clip(CircleShape)
                        .background(Color(0xFF1C1824))
                        .testTag("home_avatar_button")
                        .clickable(onClick = onAvatarClick)
                ) {
                    CollageAssetImage(
                        drawableRes = R.drawable.img_avatar_user,
                        contentDescription = stringResource(R.string.cd_user_avatar),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box {
                        IconButton(
                            onClick = onNotificationsClick,
                            modifier = Modifier
                                .size(48.dp)
                                .shadow(3.dp, CircleShape, ambientColor = AlphaInk.copy(alpha = 0.10f))
                                .clip(CircleShape)
                                .background(AlphaWhite)
                                .testTag("home_notifications_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Notifications,
                                contentDescription = stringResource(R.string.cd_notifications),
                                tint = AlphaInk,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        if (uiState.unreadNotificationCount > 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .offset(x = (-3).dp, y = 2.dp)
                                    .size(11.dp)
                                    .clip(CircleShape)
                                    .background(AlphaPurple)
                            )
                        }
                    }

                    IconButton(
                        onClick = onMenuClick,
                        modifier = Modifier
                            .size(48.dp)
                            .shadow(3.dp, CircleShape, ambientColor = AlphaInk.copy(alpha = 0.10f))
                            .clip(CircleShape)
                            .background(AlphaWhite)
                            .testTag("home_menu_button")
                    ) {
                        // Crisp minimal two-line zine menu icon
                        Canvas(modifier = Modifier.size(20.dp)) {
                            drawLine(
                                color = AlphaInk,
                                start = Offset(size.width * 0.1f, size.height * 0.36f),
                                end = Offset(size.width * 0.9f, size.height * 0.36f),
                                strokeWidth = 4.5f,
                                cap = StrokeCap.Round
                            )
                            drawLine(
                                color = AlphaInk,
                                start = Offset(size.width * 0.1f, size.height * 0.64f),
                                end = Offset(size.width * 0.9f, size.height * 0.64f),
                                strokeWidth = 4.5f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }
            }

            // Hero Tilted Acid-Lime ALPHA Card with zine stickers & 3D flip
            AlphaHeroCard(
                isFrozen = uiState.isCardFrozen,
                onToggleFreeze = onToggleCardFreeze,
                onCopyCardNumber = onCopyCardNumber,
                onSmileyTap = onSmileyTap
            )

            // Balance + Small Steps Big Freedom Sticker Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "TOTAL BALANCE",
                            fontFamily = PlusJakartaSansFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.5.sp,
                            color = AlphaInk,
                            letterSpacing = 0.5.sp
                        )
                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(CircleShape)
                                .testTag("toggle_balance_button")
                                .clickable(onClick = onToggleBalanceVisibility)
                                .padding(6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (uiState.isBalanceHidden) {
                                    Icons.Outlined.VisibilityOff
                                } else {
                                    Icons.Outlined.Visibility
                                },
                                contentDescription = stringResource(R.string.cd_toggle_balance),
                                tint = AlphaInk.copy(alpha = 0.78f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    AnimatedContent(
                        targetState = uiState.isBalanceHidden,
                        transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(140)) },
                        label = "balance_mask"
                    ) { hidden ->
                        Row(
                            verticalAlignment = Alignment.Bottom,
                            modifier = Modifier
                                .clickable(onClick = onOpenSpendingClick)
                        ) {
                            Text(
                                text = if (hidden) "$•••••" else wholePart,
                                fontFamily = ArchivoBlackFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 37.sp,
                                lineHeight = 38.sp,
                                color = AlphaInk,
                                letterSpacing = (-1.4).sp
                            )
                            Text(
                                text = if (hidden) ".••" else centsPart,
                                fontFamily = ArchivoBlackFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 20.sp,
                                lineHeight = 24.sp,
                                color = AlphaInk,
                                modifier = Modifier.padding(start = 2.dp, bottom = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (uiState.isBalanceHidden) {
                            "Total earned rewards: •••"
                        } else {
                            "Total earned rewards: $rewardsWhole"
                        },
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        color = AlphaInkMuted,
                        modifier = Modifier.clickable(onClick = onEarnMoreClick)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Clicking the torn-paper sticker opens "Your Spending" donut chart!
                SmallStepsSticker(
                    onClick = onOpenSpendingClick,
                    modifier = Modifier.testTag("small_steps_sticker")
                )
            }

            // Quick Actions Row: Receive | Send | Swap
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionTile(
                    icon = Icons.Rounded.ArrowDownward,
                    label = "Receive",
                    testTag = "quick_receive_button",
                    onClick = onReceiveClick,
                    modifier = Modifier.weight(1f)
                )
                QuickActionTile(
                    icon = Icons.Rounded.ArrowUpward,
                    label = "Send",
                    testTag = "quick_send_button",
                    onClick = onSendClick,
                    modifier = Modifier.weight(1f)
                )
                QuickActionTile(
                    icon = Icons.Rounded.SwapHoriz,
                    label = "Swap",
                    testTag = "quick_swap_button",
                    onClick = onSwapClick,
                    modifier = Modifier.weight(1f)
                )
            }

            // Bottom Promo Banner: Electric Purple "EARN MORE" + Cool Sunglasses Cat + Lime Crown
            EarnMoreCatBanner(
                isBoostActive = uiState.isEarnBoostActive,
                onClick = onEarnMoreClick
            )

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Composable
private fun QuickActionTile(
    icon: ImageVector,
    label: String,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.94f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "quick_tile_scale"
    )

    Column(
        modifier = modifier
            .height(78.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(2.dp, RoundedCornerShape(18.dp), ambientColor = AlphaInk.copy(alpha = 0.08f))
            .clip(RoundedCornerShape(18.dp))
            .background(AlphaWhite)
            .testTag(testTag)
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(color = AlphaInk.copy(alpha = 0.1f)),
                onClick = onClick
            )
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = AlphaInk,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = AlphaInk
        )
    }
}

@Composable
private fun EarnMoreCatBanner(
    isBoostActive: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "earn_banner_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(164.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(8.dp, RoundedCornerShape(26.dp), ambientColor = AlphaPurple.copy(alpha = 0.35f))
            .clip(RoundedCornerShape(26.dp))
            .background(AlphaPurple)
            .testTag("earn_more_banner")
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(color = AlphaInk.copy(alpha = 0.12f)),
                onClick = onClick
            )
    ) {
        // Left copy
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 20.dp, top = 16.dp, bottom = 16.dp)
                .fillMaxWidth(0.54f),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "EARN\nMORE",
                fontFamily = ArchivoBlackFamily,
                fontWeight = FontWeight.Black,
                fontSize = 31.sp,
                lineHeight = 30.sp,
                color = AlphaInk,
                letterSpacing = (-1.1).sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Get up to 3% APY\non your balance",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.5.sp,
                lineHeight = 17.sp,
                color = AlphaInk.copy(alpha = 0.85f)
            )
            if (isBoostActive) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(AlphaLime)
                        .padding(horizontal = 9.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "BOOST ACTIVE",
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 9.5.sp,
                        color = AlphaInk,
                        letterSpacing = 0.4.sp
                    )
                }
            }
        }

        // Cool black & white halftone cat cutout with white sunglasses
        CollageAssetImage(
            drawableRes = R.drawable.img_cat_cool,
            contentDescription = stringResource(R.string.cd_cool_cat),
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 4.dp, y = 8.dp)
                .size(146.dp)
                .rotate(-4f)
        )

        // Playful hand-drawn acid lime crown floating above the cat's ear
        HandDrawnCrown(
            color = AlphaLime,
            filled = true,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-32).dp, y = 10.dp)
                .size(44.dp)
                .rotate(14f)
        )

        // Black doodle sparks beside cat's face
        DoodleSparks(
            color = AlphaInk,
            lineCount = 3,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-128).dp, y = (-32).dp)
                .size(26.dp)
                .rotate(190f)
        )
    }
}
