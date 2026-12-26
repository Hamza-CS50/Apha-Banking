package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.CoinStackDoodle
import com.example.ui.components.CollageAssetImage
import com.example.ui.components.DoodleSparks
import com.example.ui.components.FloatingSwapMiniCards
import com.example.ui.components.HandDrawnArrowDoodle
import com.example.ui.components.MoneyMeetsPeopleSticker
import com.example.ui.components.StarburstBadge
import com.example.ui.components.TopUpCircledDoodle
import com.example.ui.theme.AlphaDarkBg
import com.example.ui.theme.AlphaInk
import com.example.ui.theme.AlphaLime
import com.example.ui.theme.AlphaPurple
import com.example.ui.theme.AlphaScriptStyle
import com.example.ui.theme.AlphaWhite
import com.example.ui.theme.ArchivoBlackFamily
import com.example.ui.theme.PlusJakartaSansFamily
import kotlinx.coroutines.delay

@Composable
fun ActionChooserScreen(
    onDepositClick: () -> Unit,
    onBuyCryptoClick: () -> Unit,
    onSwapClick: () -> Unit,
    onSendMoneyClick: () -> Unit,
    onStartJourneyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var visibleStep by remember { mutableStateOf(0) }
    LaunchedEffect(Unit) {
        for (i in 1..6) {
            delay(if (i == 1) 40L else 65L)
            visibleStep = i
        }
    }

    val infinite = rememberInfiniteTransition(label = "arrow_nudge")
    val arrowOffset by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "arrow_x"
    )
    val floatDrift by infinite.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "swap_drift"
    )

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
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Spacer(modifier = Modifier.height(6.dp))

                // Hero Headline: "What do / you want / to do today?"
                AnimatedVisibility(
                    visible = visibleStep >= 1,
                    enter = fadeIn(tween(260)) + slideInVertically(
                        initialOffsetY = { -28 },
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
                    )
                ) {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                SpanStyle(
                                    fontFamily = ArchivoBlackFamily,
                                    fontSize = 37.sp,
                                    color = AlphaWhite,
                                    letterSpacing = (-1.1).sp
                                )
                            ) {
                                append("What do\nyou want\nto do ")
                            }
                            withStyle(
                                SpanStyle(
                                    fontFamily = AlphaScriptStyle.fontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 48.sp,
                                    color = AlphaPurple
                                )
                            ) {
                                append("today?")
                            }
                        },
                        lineHeight = 40.sp,
                        modifier = Modifier.padding(bottom = 22.dp)
                    )
                }

                // 1. Deposit (Acid Lime) with hand holding coin + "Top up" doodle
                AnimatedCardEntry(visible = visibleStep >= 2) {
                    ActionCollageCard(
                        backgroundColor = AlphaLime,
                        icon = Icons.Rounded.Add,
                        title = "Deposit",
                        subtitle = "Add tokens from your wallet",
                        rotationDeg = -1.2f,
                        testTag = "action_deposit_card",
                        onClick = onDepositClick,
                        overlayContent = {
                            CollageAssetImage(
                                drawableRes = R.drawable.img_hand_coin,
                                contentDescription = stringResource(R.string.cd_hand_coin),
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .offset(x = 8.dp, y = 2.dp)
                                    .size(width = 128.dp, height = 132.dp)
                            )
                            TopUpCircledDoodle(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .offset(x = (-62).dp, y = (-8).dp)
                            )
                        }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 2. Buy Crypto (Crisp White) with purple starburst + stacked coins
                AnimatedCardEntry(visible = visibleStep >= 3) {
                    ActionCollageCard(
                        backgroundColor = AlphaWhite,
                        icon = Icons.Rounded.CreditCard,
                        title = "Buy Crypto",
                        subtitle = "With card or bank",
                        rotationDeg = 0.7f,
                        testTag = "action_buy_crypto_card",
                        onClick = onBuyCryptoClick,
                        overlayContent = {
                            StarburstBadge(
                                color = AlphaPurple,
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .offset(x = (-6).dp, y = (-6).dp)
                                    .size(116.dp)
                            )
                            DoodleSparks(
                                color = AlphaInk,
                                lineCount = 2,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .offset(x = (-2).dp, y = (-6).dp)
                                    .size(20.dp)
                            )
                            CollageAssetImage(
                                drawableRes = R.drawable.img_coins_stack,
                                contentDescription = stringResource(R.string.cd_coins_stack),
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .offset(x = (-10).dp, y = 4.dp)
                                    .size(104.dp)
                                    .rotate(-6f)
                            )
                        }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 3. Swap (Electric Purple) with floating BTC / ETH mini cards
                AnimatedCardEntry(visible = visibleStep >= 4) {
                    ActionCollageCard(
                        backgroundColor = AlphaPurple,
                        icon = Icons.Rounded.SwapHoriz,
                        title = "Swap",
                        subtitle = "Buy or sell tokens",
                        rotationDeg = -1.2f,
                        testTag = "action_swap_card",
                        onClick = onSwapClick,
                        overlayContent = {
                            FloatingSwapMiniCards(
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .offset(x = (-8).dp, y = floatDrift.dp)
                            )
                        }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 4. Send Money (Crisp White) with torn purple "MONEY MEETS PEOPLE" tape sticker
                AnimatedCardEntry(visible = visibleStep >= 5) {
                    ActionCollageCard(
                        backgroundColor = AlphaWhite,
                        icon = Icons.AutoMirrored.Rounded.Send,
                        title = "Send Money",
                        subtitle = "To friends, anywhere",
                        rotationDeg = 0.6f,
                        testTag = "action_send_money_card",
                        onClick = onSendMoneyClick,
                        overlayContent = {
                            MoneyMeetsPeopleSticker(
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .offset(x = (-8).dp, y = 10.dp)
                            )
                        }
                    )
                }
            }

            // Bottom CTA: Coin stack doodle + "START YOUR JOURNEY" + pulsing arrow
            AnimatedVisibility(
                visible = visibleStep >= 6,
                enter = fadeIn(tween(300)) + slideInVertically(initialOffsetY = { 24 })
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp, bottom = 8.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .testTag("start_journey_button")
                        .clickable(onClick = onStartJourneyClick)
                        .padding(horizontal = 8.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    CoinStackDoodle()
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "START YOUR\nJOURNEY",
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        lineHeight = 20.sp,
                        color = AlphaWhite,
                        letterSpacing = 0.4.sp
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    HandDrawnArrowDoodle(
                        modifier = Modifier.offset(x = arrowOffset.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun AnimatedCardEntry(
    visible: Boolean,
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(240)) + slideInVertically(
            initialOffsetY = { 38 },
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        )
    ) {
        content()
    }
}

@Composable
private fun ActionCollageCard(
    backgroundColor: Color,
    icon: ImageVector,
    title: String,
    subtitle: String,
    rotationDeg: Float,
    testTag: String,
    onClick: () -> Unit,
    overlayContent: @Composable androidx.compose.foundation.layout.BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.965f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "action_card_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(102.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                rotationZ = rotationDeg
            }
    ) {
        // Solid chunky rounded slab
        Box(
            modifier = Modifier
                .fillMaxSize()
                .shadow(6.dp, RoundedCornerShape(24.dp), ambientColor = AlphaInk.copy(alpha = 0.35f))
                .clip(RoundedCornerShape(24.dp))
                .background(backgroundColor)
                .testTag(testTag)
                .clickable(
                    interactionSource = interactionSource,
                    indication = androidx.compose.material3.ripple(color = AlphaInk.copy(alpha = 0.14f)),
                    onClick = onClick
                )
                .padding(horizontal = 18.dp, vertical = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .fillMaxWidth(0.68f)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(AlphaInk),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = AlphaWhite,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = title,
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        lineHeight = 22.sp,
                        color = AlphaInk,
                        letterSpacing = (-0.3).sp
                    )
                    Text(
                        text = subtitle,
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 12.5.sp,
                        lineHeight = 16.sp,
                        color = AlphaInk.copy(alpha = 0.72f)
                    )
                }
            }
        }

        // Unclipped collage overlay so hands, coins, starbursts & tape break card edges naturally!
        overlayContent()
    }
}
