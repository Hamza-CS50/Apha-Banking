package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.DonutLarge
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AlphaScreen
import com.example.model.AlphaUiState
import com.example.model.CryptoAsset
import com.example.model.SpendCategoryId
import com.example.model.TransactionItem
import com.example.model.TxType
import com.example.ui.screens.categoryIconFor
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
fun NotificationsSheetContent(
    uiState: AlphaUiState,
    onMarkAllRead: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SheetHeader(
                title = "Alerts",
                subtitle = "${uiState.unreadNotificationCount} unread",
                accentColor = AlphaPurple
            )
            if (uiState.unreadNotificationCount > 0) {
                Text(
                    text = "Mark all read",
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.5.sp,
                    color = AlphaLime,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .testTag("mark_all_read_button")
                        .clickable(onClick = onMarkAllRead)
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                )
            }
        }

        uiState.notifications.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(AlphaDarkSurfaceHigh)
                    .padding(14.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .padding(top = 5.dp)
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(if (item.isUnread) AlphaPurple else AlphaSilver.copy(alpha = 0.4f))
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = item.title,
                            fontFamily = PlusJakartaSansFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.5.sp,
                            color = AlphaWhite
                        )
                        Text(
                            text = item.timeAgo,
                            fontFamily = PlusJakartaSansFamily,
                            fontSize = 11.sp,
                            color = AlphaSilver
                        )
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = item.message,
                        fontFamily = PlusJakartaSansFamily,
                        fontSize = 12.5.sp,
                        color = AlphaSilver
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun ActivityHistorySheetContent(
    transactions: List<TransactionItem>
) {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "In", "Out", "Crypto")
    val filtered = remember(transactions, selectedFilter) {
        when (selectedFilter) {
            "In" -> transactions.filter { it.isPositive && it.type != TxType.SWAP }
            "Out" -> transactions.filter { !it.isPositive }
            "Crypto" -> transactions.filter { it.type == TxType.BUY_CRYPTO || it.type == TxType.SWAP }
            else -> transactions
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SheetHeader(
            title = "Activity Details",
            subtitle = "${filtered.size} simulated transactions",
            accentColor = AlphaLime
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filters.forEach { label ->
                PresetPill(
                    text = label,
                    isSelected = selectedFilter == label,
                    accent = AlphaLime,
                    onClick = { selectedFilter = label },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 360.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filtered, key = { it.id }) { tx ->
                TransactionRow(tx = tx)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun CategoryDetailSheetContent(
    categoryId: SpendCategoryId,
    uiState: AlphaUiState,
    onAddSimulatedPurchase: (String, Double) -> Unit
) {
    val category = uiState.categories.find { it.id == categoryId }
    val catTransactions = remember(uiState.transactions, categoryId) {
        uiState.transactions.filter { it.category == categoryId }
    }
    var purchaseLabel by remember { mutableStateOf("") }
    var purchaseAmount by remember { mutableStateOf("15") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(categoryId.color),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = categoryIconFor(categoryId),
                    contentDescription = categoryId.displayName,
                    tint = AlphaInk,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column {
                Text(
                    text = categoryId.displayName,
                    fontFamily = ArchivoBlackFamily,
                    fontSize = 22.sp,
                    color = AlphaWhite
                )
                Text(
                    text = "${AlphaBankingViewModel.formatCurrency(category?.amount ?: 0.0)}  •  ${category?.percent ?: 0}% of spend",
                    fontFamily = PlusJakartaSansFamily,
                    fontSize = 13.sp,
                    color = AlphaSilver
                )
            }
        }

        // Quick simulated purchase adder so user can watch donut chart animate live!
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = purchaseLabel,
                onValueChange = { purchaseLabel = it.take(24) },
                placeholder = { Text("Test item (e.g. Snack)") },
                singleLine = true,
                colors = zineTextFieldColors(categoryId.color),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1.4f)
            )
            OutlinedTextField(
                value = purchaseAmount,
                onValueChange = { if (it.length <= 6 && it.all { c -> c.isDigit() || c == '.' }) purchaseAmount = it },
                prefix = { Text("$", color = categoryId.color, fontFamily = ArchivoBlackFamily) },
                singleLine = true,
                colors = zineTextFieldColors(categoryId.color),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(0.8f)
            )
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(categoryId.color)
                    .testTag("add_category_purchase_button")
                    .clickable {
                        val amt = purchaseAmount.toDoubleOrNull() ?: 0.0
                        if (amt > 0.0) {
                            onAddSimulatedPurchase(purchaseLabel, amt)
                            purchaseLabel = ""
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Log simulated purchase",
                    tint = AlphaInk
                )
            }
        }

        if (catTransactions.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(AlphaDarkSurfaceHigh)
                    .padding(18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No recent items yet — add a quick test spend above!",
                    fontFamily = PlusJakartaSansFamily,
                    fontSize = 13.sp,
                    color = AlphaSilver
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 260.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(catTransactions, key = { it.id }) { tx ->
                    TransactionRow(tx = tx)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun MenuDrawerSheetContent(
    uiState: AlphaUiState,
    onNavigate: (AlphaScreen) -> Unit,
    onOpenWallet: () -> Unit,
    onResetDemo: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SheetHeader(
            title = "Alpha Banking",
            subtitle = "Jump between screens or reset demo",
            accentColor = AlphaLime
        )

        MenuJumpRow(
            icon = Icons.Rounded.RocketLaunch,
            title = "What do you want to do today?",
            subtitle = "Launch action chooser",
            accent = AlphaPurple,
            isActive = uiState.currentScreen == AlphaScreen.ACTION_CHOOSER,
            testTag = "menu_go_actions",
            onClick = { onNavigate(AlphaScreen.ACTION_CHOOSER) }
        )
        MenuJumpRow(
            icon = Icons.Rounded.CreditCard,
            title = "ALPHA Card Home",
            subtitle = "Balance, card & Earn More",
            accent = AlphaLime,
            isActive = uiState.currentScreen == AlphaScreen.HOME_DASHBOARD,
            testTag = "menu_go_home",
            onClick = { onNavigate(AlphaScreen.HOME_DASHBOARD) }
        )
        MenuJumpRow(
            icon = Icons.Rounded.DonutLarge,
            title = "Your Spending",
            subtitle = "Donut chart & categories",
            accent = Color(0xFFF038B2),
            isActive = uiState.currentScreen == AlphaScreen.SPENDING_ANALYTICS,
            testTag = "menu_go_spending",
            onClick = { onNavigate(AlphaScreen.SPENDING_ANALYTICS) }
        )
        MenuJumpRow(
            icon = Icons.Rounded.AccountBalanceWallet,
            title = "Crypto Vault",
            subtitle = "BTC & ETH simulated holdings",
            accent = Color(0xFF7BC4FA),
            isActive = false,
            testTag = "menu_go_wallet",
            onClick = onOpenWallet
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(AlphaDarkSurfaceHigh)
                .testTag("menu_reset_demo_button")
                .clickable(onClick = onResetDemo)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = "Reset demo data",
                tint = AlphaLime,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Reset Demo Balances",
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = AlphaLime
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun WalletHoldingsSheetContent(uiState: AlphaUiState) {
    val btcUsd = uiState.btcHoldings * CryptoAsset.BTC.usdPrice
    val ethUsd = uiState.ethHoldings * CryptoAsset.ETH.usdPrice

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1C1824))
            ) {
                CollageAssetImage(
                    drawableRes = R.drawable.img_avatar_user,
                    contentDescription = stringResource(R.string.cd_user_avatar),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(56.dp)
                )
            }
            Column {
                Text(
                    text = "@alpha.you",
                    fontFamily = ArchivoBlackFamily,
                    fontSize = 20.sp,
                    color = AlphaWhite
                )
                Text(
                    text = "ALPHA Kid Smart Account (Simulated)",
                    fontFamily = PlusJakartaSansFamily,
                    fontSize = 12.5.sp,
                    color = AlphaSilver
                )
            }
        }

        HoldingCard(
            symbol = "USD",
            name = "ALPHA Cash",
            amount = AlphaBankingViewModel.formatCurrency(uiState.balance),
            sub = "Card ${if (uiState.isCardFrozen) "Frozen" else "Active"}",
            accent = AlphaLime
        )
        HoldingCard(
            symbol = "BTC",
            name = "Bitcoin",
            amount = String.format(Locale.US, "%.4f BTC", uiState.btcHoldings),
            sub = "≈ ${AlphaBankingViewModel.formatCurrency(btcUsd)}",
            accent = Color(0xFFFA9F42)
        )
        HoldingCard(
            symbol = "ETH",
            name = "Ethereum",
            amount = String.format(Locale.US, "%.3f ETH", uiState.ethHoldings),
            sub = "≈ ${AlphaBankingViewModel.formatCurrency(ethUsd)}",
            accent = AlphaPurple
        )

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun HoldingCard(
    symbol: String,
    name: String,
    amount: String,
    sub: String,
    accent: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AlphaDarkSurfaceHigh)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(accent),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = symbol.take(1),
                    fontFamily = ArchivoBlackFamily,
                    fontSize = 16.sp,
                    color = AlphaInk
                )
            }
            Column {
                Text(
                    text = name,
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = AlphaWhite
                )
                Text(
                    text = sub,
                    fontFamily = PlusJakartaSansFamily,
                    fontSize = 12.sp,
                    color = AlphaSilver
                )
            }
        }
        Text(
            text = amount,
            fontFamily = ArchivoBlackFamily,
            fontSize = 14.5.sp,
            color = AlphaWhite
        )
    }
}

@Composable
private fun MenuJumpRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accent: Color,
    isActive: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(if (isActive) accent.copy(alpha = 0.2f) else AlphaDarkSurfaceHigh)
            .testTag(testTag)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(accent),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = AlphaInk, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.5.sp,
                color = AlphaWhite
            )
            Text(
                text = subtitle,
                fontFamily = PlusJakartaSansFamily,
                fontSize = 12.sp,
                color = AlphaSilver
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            tint = if (isActive) accent else AlphaSilver,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
private fun TransactionRow(tx: TransactionItem) {
    val badgeColor = tx.category?.color ?: if (tx.isPositive) AlphaLime else AlphaPurple
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(AlphaDarkSurfaceHigh)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(badgeColor),
            contentAlignment = Alignment.Center
        ) {
            if (tx.category != null) {
                Icon(
                    imageVector = categoryIconFor(tx.category),
                    contentDescription = null,
                    tint = AlphaInk,
                    modifier = Modifier.size(18.dp)
                )
            } else {
                Text(
                    text = if (tx.isPositive) "+" else "↗",
                    fontFamily = ArchivoBlackFamily,
                    fontSize = 15.sp,
                    color = AlphaInk
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = tx.title,
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = AlphaWhite
            )
            Text(
                text = "${tx.subtitle} • ${tx.timestamp}",
                fontFamily = PlusJakartaSansFamily,
                fontSize = 11.5.sp,
                color = AlphaSilver
            )
        }
        Text(
            text = tx.amountText,
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = if (tx.isPositive) AlphaLime else AlphaWhite
        )
    }
}
