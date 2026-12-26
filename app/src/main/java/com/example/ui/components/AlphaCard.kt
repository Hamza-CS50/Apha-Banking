package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.AlphaInk
import com.example.ui.theme.AlphaLime
import com.example.ui.theme.AlphaWhite
import com.example.ui.theme.ArchivoBlackFamily
import com.example.ui.theme.PlusJakartaSansFamily

/**
 * Hero tilted acid-lime ALPHA debit card with playful collage stickers and interactive 3D flip.
 */
@Composable
fun AlphaHeroCard(
    isFrozen: Boolean,
    onToggleFreeze: () -> Unit,
    onCopyCardNumber: () -> Unit,
    onSmileyTap: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFlipped by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val rotationY by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "card_flip"
    )
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.965f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "card_scale"
    )
    val density = LocalDensity.current.density
    val cardDesc = stringResource(R.string.cd_alpha_card)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 18.dp, bottom = 14.dp, start = 4.dp, end = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        // Playful black doodle hashes outside card corners
        DoodleSparks(
            color = AlphaInk,
            lineCount = 2,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 96.dp, y = (-16).dp)
                .size(22.dp)
                .rotate(-12f)
        )
        Text(
            text = ">",
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Black,
            fontSize = 18.sp,
            color = AlphaInk,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-6).dp, y = (-24).dp)
                .rotate(-10f)
        )

        // Rotatable 3D Card Container
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .aspectRatio(1.60f)
                .graphicsLayer {
                    scaleX = pressScale
                    scaleY = pressScale
                    rotationZ = if (isFlipped) 1.5f else -3.8f
                    this.rotationY = rotationY
                    cameraDistance = 14f * density
                }
                .shadow(
                    elevation = 18.dp,
                    shape = RoundedCornerShape(22.dp),
                    ambientColor = AlphaInk.copy(alpha = 0.25f),
                    spotColor = AlphaInk.copy(alpha = 0.22f)
                )
                .clip(RoundedCornerShape(22.dp))
                .background(if (isFrozen) Color(0xFFDDE8FF) else AlphaLime)
                .border(
                    width = if (isFrozen) 2.dp else 0.dp,
                    color = if (isFrozen) Color(0xFF4F7CE6) else Color.Transparent,
                    shape = RoundedCornerShape(22.dp)
                )
                .testTag("alpha_hero_card")
                .semantics { contentDescription = cardDesc }
                .clickable(
                    interactionSource = interactionSource,
                    indication = null
                ) { isFlipped = !isFlipped }
        ) {
            if (rotationY <= 90f) {
                AlphaCardFront(isFrozen = isFrozen)
            } else {
                AlphaCardBack(
                    isFrozen = isFrozen,
                    onToggleFreeze = onToggleFreeze,
                    onCopyCardNumber = onCopyCardNumber,
                    modifier = Modifier.graphicsLayer { this.rotationY = 180f }
                )
            }
        }

        // Overlapping zine stickers only when front face is visible
        if (rotationY <= 90f) {
            MoneyCoolerSticker(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = (-2).dp, y = (-6).dp)
            )
            SmileySticker(
                size = 56.dp,
                onTap = onSmileyTap,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 6.dp, y = (-16).dp)
            )
        }
    }
}

@Composable
private fun AlphaCardFront(isFrozen: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 18.dp)
    ) {
        if (isFrozen) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .clip(RoundedCornerShape(50.dp))
                    .background(AlphaInk)
                    .padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AcUnit,
                    contentDescription = null,
                    tint = AlphaWhite,
                    modifier = Modifier.size(12.dp)
                )
                Text(
                    text = "FROZEN",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 10.sp,
                    color = AlphaWhite,
                    letterSpacing = 0.6.sp
                )
            }
        }

        // Center EMV chip + bold ALPHA wordmark matching KA$H layout
        Row(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .offset(y = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            CardEmvChip()
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "ALPHA",
                fontFamily = ArchivoBlackFamily,
                fontWeight = FontWeight.Black,
                fontSize = 42.sp,
                lineHeight = 42.sp,
                color = AlphaInk,
                letterSpacing = (-1.6).sp
            )
        }

        // Bottom-left tagline
        Column(modifier = Modifier.align(Alignment.BottomStart)) {
            Text(
                text = "YOUR MONEY",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 9.5.sp,
                lineHeight = 11.sp,
                color = AlphaInk.copy(alpha = 0.85f),
                letterSpacing = 0.4.sp
            )
            Text(
                text = "YOUR RULES",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 9.5.sp,
                lineHeight = 11.sp,
                color = AlphaInk.copy(alpha = 0.85f),
                letterSpacing = 0.4.sp
            )
        }

        // Bottom-right VISA wordmark
        Text(
            text = "VISA",
            fontFamily = ArchivoBlackFamily,
            fontWeight = FontWeight.Black,
            fontSize = 18.sp,
            color = AlphaInk,
            letterSpacing = 0.5.sp,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
private fun AlphaCardBack(
    isFrozen: Boolean,
    onToggleFreeze: () -> Unit,
    onCopyCardNumber: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Magnetic stripe
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(34.dp)
                .background(AlphaInk)
        )

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Text(
                text = "CARD NUMBER (SIMULATED)",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 9.5.sp,
                color = AlphaInk.copy(alpha = 0.65f),
                letterSpacing = 0.8.sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "4532  8810  2026  9410",
                    fontFamily = ArchivoBlackFamily,
                    fontSize = 16.sp,
                    color = AlphaInk,
                    letterSpacing = 0.8.sp
                )
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(AlphaInk)
                        .testTag("copy_card_button")
                        .clickable(onClick = onCopyCardNumber)
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ContentCopy,
                        contentDescription = "Copy card number",
                        tint = AlphaLime,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "Copy",
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = AlphaLime
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                Column {
                    Text(
                        text = "EXP",
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.sp,
                        color = AlphaInk.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "09/29",
                        fontFamily = ArchivoBlackFamily,
                        fontSize = 13.sp,
                        color = AlphaInk
                    )
                }
                Column {
                    Text(
                        text = "CVV",
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.sp,
                        color = AlphaInk.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "420",
                        fontFamily = ArchivoBlackFamily,
                        fontSize = 13.sp,
                        color = AlphaInk
                    )
                }
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50.dp))
                    .background(if (isFrozen) AlphaInk else AlphaWhite.copy(alpha = 0.8f))
                    .border(1.2.dp, AlphaInk, RoundedCornerShape(50.dp))
                    .testTag("freeze_card_button")
                    .clickable(onClick = onToggleFreeze)
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Icon(
                    imageVector = if (isFrozen) Icons.Rounded.LockOpen else Icons.Rounded.AcUnit,
                    contentDescription = null,
                    tint = if (isFrozen) AlphaLime else AlphaInk,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = if (isFrozen) "Unfreeze" else "Freeze card",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.5.sp,
                    color = if (isFrozen) AlphaLime else AlphaInk
                )
            }
        }
    }
}
