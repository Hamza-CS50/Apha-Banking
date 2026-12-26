package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AlphaUiState
import com.example.model.ContactItem
import com.example.model.CryptoAsset
import com.example.ui.theme.AlphaDarkBorder
import com.example.ui.theme.AlphaDarkSurface
import com.example.ui.theme.AlphaDarkSurfaceHigh
import com.example.ui.theme.AlphaInk
import com.example.ui.theme.AlphaLime
import com.example.ui.theme.AlphaPurple
import com.example.ui.theme.AlphaSilver
import com.example.ui.theme.AlphaWhite
import com.example.ui.theme.ArchivoBlackFamily
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.viewmodel.AlphaBankingViewModel
import java.util.Locale

@Composable
fun DepositSheetContent(
    currentBalance: Double,
    onConfirmDeposit: (Double, String) -> Unit
) {
    var amountText by remember { mutableStateOf("100") }
    var selectedSource by remember { mutableStateOf("Parent Allowance") }
    val presets = listOf(25, 50, 100, 500)
    val sources = listOf("Parent Allowance", "Piggy Vault", "Debit Card")
    val parsedAmount = amountText.toDoubleOrNull() ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SheetHeader(
            title = "Deposit",
            subtitle = "Balance: ${AlphaBankingViewModel.formatCurrency(currentBalance)}",
            accentColor = AlphaLime
        )

        OutlinedTextField(
            value = amountText,
            onValueChange = { input ->
                if (input.length <= 8 && input.all { it.isDigit() || it == '.' }) amountText = input
            },
            label = { Text("Amount (USD)") },
            prefix = { Text("$", fontFamily = ArchivoBlackFamily, color = AlphaLime) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            colors = zineTextFieldColors(AlphaLime),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("deposit_amount_input")
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            presets.forEach { preset ->
                val isSelected = parsedAmount == preset.toDouble()
                PresetPill(
                    text = "+$$preset",
                    isSelected = isSelected,
                    accent = AlphaLime,
                    onClick = { amountText = preset.toString() },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "SOURCE",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = AlphaSilver,
                letterSpacing = 0.8.sp
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                sources.forEach { source ->
                    PresetPill(
                        text = source.split(" ").first(),
                        isSelected = selectedSource == source,
                        accent = AlphaPurple,
                        onClick = { selectedSource = source },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        PrimaryZineButton(
            text = "Top Up ${AlphaBankingViewModel.formatCurrency(parsedAmount)}",
            containerColor = AlphaLime,
            testTag = "confirm_deposit_button",
            enabled = parsedAmount > 0.0,
            onClick = { onConfirmDeposit(parsedAmount, selectedSource) }
        )

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun BuyCryptoSheetContent(
    currentBalance: Double,
    onConfirmBuy: (CryptoAsset, Double) -> Unit
) {
    var selectedAsset by remember { mutableStateOf(CryptoAsset.BTC) }
    var amountText by remember { mutableStateOf("150") }
    val parsedUsd = amountText.toDoubleOrNull() ?: 0.0
    val estimatedUnits = parsedUsd / selectedAsset.usdPrice

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SheetHeader(
            title = "Buy Crypto",
            subtitle = "Available: ${AlphaBankingViewModel.formatCurrency(currentBalance)} (simulated)",
            accentColor = AlphaPurple
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            listOf(CryptoAsset.BTC, CryptoAsset.ETH).forEach { asset ->
                val active = selectedAsset == asset
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (active) AlphaPurple else AlphaDarkSurfaceHigh)
                        .border(
                            width = 1.5.dp,
                            color = if (active) AlphaWhite.copy(alpha = 0.5f) else AlphaDarkBorder,
                            shape = RoundedCornerShape(18.dp)
                        )
                        .clickable { selectedAsset = asset }
                        .padding(14.dp)
                ) {
                    Text(
                        text = if (asset == CryptoAsset.BTC) "₿ BTC" else "◆ ETH",
                        fontFamily = ArchivoBlackFamily,
                        fontSize = 18.sp,
                        color = if (active) AlphaInk else AlphaWhite
                    )
                    Text(
                        text = AlphaBankingViewModel.formatCurrency(asset.usdPrice),
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = if (active) AlphaInk.copy(alpha = 0.78f) else AlphaSilver
                    )
                }
            }
        }

        OutlinedTextField(
            value = amountText,
            onValueChange = { input ->
                if (input.length <= 8 && input.all { it.isDigit() || it == '.' }) amountText = input
            },
            label = { Text("Spend USD") },
            prefix = { Text("$", fontFamily = ArchivoBlackFamily, color = AlphaPurple) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            colors = zineTextFieldColors(AlphaPurple),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("buy_crypto_amount_input")
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(50, 150, 300, 500).forEach { preset ->
                PresetPill(
                    text = "$$preset",
                    isSelected = parsedUsd == preset.toDouble(),
                    accent = AlphaLime,
                    onClick = { amountText = preset.toString() },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(AlphaDarkSurfaceHigh)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "You get (est.)",
                fontFamily = PlusJakartaSansFamily,
                fontSize = 13.sp,
                color = AlphaSilver
            )
            Text(
                text = String.format(Locale.US, "%.5f %s", estimatedUnits, selectedAsset.symbol),
                fontFamily = ArchivoBlackFamily,
                fontSize = 15.sp,
                color = AlphaLime
            )
        }

        PrimaryZineButton(
            text = "Buy ${selectedAsset.symbol} Now",
            containerColor = AlphaLime,
            testTag = "confirm_buy_crypto_button",
            enabled = parsedUsd > 0.0 && parsedUsd <= currentBalance,
            onClick = { onConfirmBuy(selectedAsset, parsedUsd) }
        )

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun SwapSheetContent(
    uiState: AlphaUiState,
    onConfirmSwap: (CryptoAsset, CryptoAsset, Double) -> Unit
) {
    var fromAsset by remember { mutableStateOf(CryptoAsset.BTC) }
    var toAsset by remember { mutableStateOf(CryptoAsset.ETH) }
    var amountUsdText by remember { mutableStateOf("200") }
    var flipCount by remember { mutableStateOf(0) }
    val spin by animateFloatAsState(
        targetValue = flipCount * 180f,
        animationSpec = spring(dampingRatio = 0.65f),
        label = "swap_spin"
    )
    val parsedUsd = amountUsdText.toDoubleOrNull() ?: 0.0
    val fromUnits = parsedUsd / fromAsset.usdPrice
    val toUnits = parsedUsd / toAsset.usdPrice

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SheetHeader(
            title = "Swap Tokens",
            subtitle = "Instant zero-fee simulated swap",
            accentColor = AlphaPurple
        )

        // From Box
        SwapAssetRow(
            label = "FROM",
            asset = fromAsset,
            unitsPreview = String.format(Locale.US, "%.5f %s", fromUnits, fromAsset.symbol),
            usdValue = AlphaBankingViewModel.formatCurrency(parsedUsd),
            bgColor = AlphaDarkSurfaceHigh
        )

        // Flip Direction Button
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(AlphaLime)
                    .testTag("swap_flip_button")
                    .clickable {
                        val temp = fromAsset
                        fromAsset = toAsset
                        toAsset = temp
                        flipCount++
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.SwapVert,
                    contentDescription = "Flip swap direction",
                    tint = AlphaInk,
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(spin)
                )
            }
        }

        // To Box
        SwapAssetRow(
            label = "TO",
            asset = toAsset,
            unitsPreview = String.format(Locale.US, "%.5f %s", toUnits, toAsset.symbol),
            usdValue = AlphaBankingViewModel.formatCurrency(parsedUsd),
            bgColor = AlphaPurple.copy(alpha = 0.22f)
        )

        OutlinedTextField(
            value = amountUsdText,
            onValueChange = { input ->
                if (input.length <= 8 && input.all { it.isDigit() || it == '.' }) amountUsdText = input
            },
            label = { Text("Swap Value (USD)") },
            prefix = { Text("$", fontFamily = ArchivoBlackFamily, color = AlphaPurple) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            colors = zineTextFieldColors(AlphaPurple),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(CryptoAsset.USD, CryptoAsset.BTC, CryptoAsset.ETH).forEach { asset ->
                PresetPill(
                    text = "Pay ${asset.symbol}",
                    isSelected = fromAsset == asset,
                    accent = AlphaLime,
                    onClick = {
                        if (toAsset == asset) toAsset = fromAsset
                        fromAsset = asset
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Text(
            text = "Holdings: ${String.format(Locale.US, "%.4f BTC", uiState.btcHoldings)}  •  ${
                String.format(Locale.US, "%.3f ETH", uiState.ethHoldings)
            }",
            fontFamily = PlusJakartaSansFamily,
            fontSize = 12.sp,
            color = AlphaSilver
        )

        PrimaryZineButton(
            text = "Swap ${fromAsset.symbol} → ${toAsset.symbol}",
            containerColor = AlphaPurple,
            testTag = "confirm_swap_button",
            enabled = parsedUsd > 0.0 && fromAsset != toAsset,
            onClick = { onConfirmSwap(fromAsset, toAsset, parsedUsd) }
        )

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun SwapAssetRow(
    label: String,
    asset: CryptoAsset,
    unitsPreview: String,
    usdValue: String,
    bgColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(bgColor)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = label,
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                color = AlphaSilver,
                letterSpacing = 0.8.sp
            )
            Text(
                text = asset.symbol,
                fontFamily = ArchivoBlackFamily,
                fontSize = 20.sp,
                color = AlphaWhite
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = unitsPreview,
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                color = AlphaLime
            )
            Text(
                text = "≈ $usdValue",
                fontFamily = PlusJakartaSansFamily,
                fontSize = 12.sp,
                color = AlphaSilver
            )
        }
    }
}

@Composable
fun SendMoneySheetContent(
    contacts: List<ContactItem>,
    currentBalance: Double,
    onConfirmSend: (ContactItem, Double, String) -> Unit
) {
    var selectedContact by remember { mutableStateOf(contacts.first()) }
    var amountText by remember { mutableStateOf("25") }
    var note by remember { mutableStateOf("") }
    val parsedAmount = amountText.toDoubleOrNull() ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SheetHeader(
            title = "Send Money",
            subtitle = "To friends, anywhere • Bal: ${AlphaBankingViewModel.formatCurrency(currentBalance)}",
            accentColor = AlphaWhite
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            contacts.forEach { contact ->
                val isSelected = selectedContact.id == contact.id
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { selectedContact = contact }
                        .padding(horizontal = 6.dp, vertical = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(contact.badgeColor)
                            .border(
                                width = if (isSelected) 3.dp else 0.dp,
                                color = if (isSelected) AlphaWhite else Color.Transparent,
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = contact.initials,
                            fontFamily = ArchivoBlackFamily,
                            fontSize = 16.sp,
                            color = AlphaInk
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = contact.name,
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                        fontSize = 12.5.sp,
                        color = if (isSelected) AlphaLime else AlphaWhite
                    )
                }
            }
        }

        OutlinedTextField(
            value = amountText,
            onValueChange = { input ->
                if (input.length <= 8 && input.all { it.isDigit() || it == '.' }) amountText = input
            },
            label = { Text("Amount (USD)") },
            prefix = { Text("$", fontFamily = ArchivoBlackFamily, color = AlphaLime) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            colors = zineTextFieldColors(AlphaLime),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("send_amount_input")
        )

        OutlinedTextField(
            value = note,
            onValueChange = { note = it.take(40) },
            label = { Text("Add a note (optional)") },
            singleLine = true,
            colors = zineTextFieldColors(AlphaPurple),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        )

        PrimaryZineButton(
            text = "Send ${AlphaBankingViewModel.formatCurrency(parsedAmount)} to ${selectedContact.name}",
            containerColor = AlphaLime,
            testTag = "confirm_send_button",
            enabled = parsedAmount > 0.0 && parsedAmount <= currentBalance,
            onClick = { onConfirmSend(selectedContact, parsedAmount, note) }
        )

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun ReceiveMoneySheetContent(
    onCopyHandle: () -> Unit,
    onSimulateReceive: (Double) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SheetHeader(
            title = "Receive Money",
            subtitle = "Share your ALPHA tag or QR code",
            accentColor = AlphaLime
        )

        // Stylized Zine QR block (simulated)
        Box(
            modifier = Modifier
                .size(176.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(AlphaLime)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(144.dp)) {
                val cells = 7
                val cell = size.width / cells
                val pattern = listOf(
                    "1110111",
                    "1010101",
                    "1111111",
                    "0101010",
                    "1110101",
                    "1011011",
                    "1110111"
                )
                pattern.forEachIndexed { r, row ->
                    row.forEachIndexed { c, ch ->
                        if (ch == '1') {
                            drawRoundRect(
                                color = AlphaInk,
                                topLeft = Offset(c * cell + 2f, r * cell + 2f),
                                size = Size(cell - 4f, cell - 4f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(6f, 6f)
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(50.dp))
                .background(AlphaDarkSurfaceHigh)
                .testTag("copy_handle_button")
                .clickable(onClick = onCopyHandle)
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "@alpha.you",
                fontFamily = ArchivoBlackFamily,
                fontSize = 16.sp,
                color = AlphaWhite
            )
            Icon(
                imageVector = Icons.Rounded.ContentCopy,
                contentDescription = "Copy tag",
                tint = AlphaLime,
                modifier = Modifier.size(18.dp)
            )
        }

        PrimaryZineButton(
            text = "Simulate Incoming +$40.00",
            containerColor = AlphaPurple,
            testTag = "simulate_receive_button",
            enabled = true,
            onClick = { onSimulateReceive(40.0) }
        )

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun EarnMoreSheetContent(
    uiState: AlphaUiState,
    onToggleBoost: () -> Unit
) {
    var projectedBalance by remember { mutableFloatStateOf(uiState.balance.toFloat().coerceIn(500f, 25000f)) }
    val yearlyEarnings = projectedBalance * (uiState.earnApyPercent / 100.0)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SheetHeader(
            title = "EARN MORE (3% APY)",
            subtitle = "Grow your balance automatically every month",
            accentColor = AlphaPurple
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(AlphaPurple)
                .padding(18.dp)
        ) {
            Column {
                Text(
                    text = "PROJECTED YEARLY REWARD",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Black,
                    fontSize = 11.sp,
                    color = AlphaInk.copy(alpha = 0.72f),
                    letterSpacing = 0.6.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "+${AlphaBankingViewModel.formatCurrency(yearlyEarnings)}",
                    fontFamily = ArchivoBlackFamily,
                    fontSize = 36.sp,
                    color = AlphaInk
                )
                Text(
                    text = "On a ${AlphaBankingViewModel.formatCurrency(projectedBalance.toDouble())} balance",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = AlphaInk.copy(alpha = 0.8f)
                )
            }
        }

        Column {
            Text(
                text = "Try different savings balance",
                fontFamily = PlusJakartaSansFamily,
                fontSize = 12.5.sp,
                color = AlphaSilver
            )
            Slider(
                value = projectedBalance,
                onValueChange = { projectedBalance = it },
                valueRange = 500f..25000f,
                colors = SliderDefaults.colors(
                    thumbColor = AlphaLime,
                    activeTrackColor = AlphaLime,
                    inactiveTrackColor = AlphaDarkSurfaceHigh
                )
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(AlphaDarkSurfaceHigh)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "3% APY Rewards Boost",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = AlphaWhite
                )
                Text(
                    text = if (uiState.isEarnBoostActive) "Earning rewards right now" else "Tap to activate +$5 bonus",
                    fontFamily = PlusJakartaSansFamily,
                    fontSize = 12.sp,
                    color = if (uiState.isEarnBoostActive) AlphaLime else AlphaSilver
                )
            }
            Switch(
                checked = uiState.isEarnBoostActive,
                onCheckedChange = { onToggleBoost() },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = AlphaInk,
                    checkedTrackColor = AlphaLime,
                    uncheckedThumbColor = AlphaWhite,
                    uncheckedTrackColor = AlphaDarkBorder
                ),
                modifier = Modifier.testTag("earn_boost_switch")
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
internal fun SheetHeader(
    title: String,
    subtitle: String,
    accentColor: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(accentColor)
        )
        Column {
            Text(
                text = title,
                fontFamily = ArchivoBlackFamily,
                fontSize = 22.sp,
                color = AlphaWhite,
                letterSpacing = (-0.5).sp
            )
            Text(
                text = subtitle,
                fontFamily = PlusJakartaSansFamily,
                fontSize = 12.5.sp,
                color = AlphaSilver
            )
        }
    }
}

@Composable
internal fun PresetPill(
    text: String,
    isSelected: Boolean,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) accent else AlphaDarkSurfaceHigh)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 12.5.sp,
            color = if (isSelected) AlphaInk else AlphaWhite
        )
    }
}

@Composable
internal fun PrimaryZineButton(
    text: String,
    containerColor: Color,
    testTag: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = AlphaInk,
            disabledContainerColor = AlphaDarkSurfaceHigh,
            disabledContentColor = AlphaSilver
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .testTag(testTag)
    ) {
        Icon(
            imageVector = Icons.Rounded.Check,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.sp
        )
    }
}

@Composable
internal fun zineTextFieldColors(accent: Color) = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = accent,
    unfocusedBorderColor = AlphaDarkBorder,
    focusedTextColor = AlphaWhite,
    unfocusedTextColor = AlphaWhite,
    focusedLabelColor = accent,
    unfocusedLabelColor = AlphaSilver,
    cursorColor = accent,
    focusedContainerColor = AlphaDarkSurface,
    unfocusedContainerColor = AlphaDarkSurface
)
