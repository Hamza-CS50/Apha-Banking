package com.example

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.ActiveSheet
import com.example.model.AlphaScreen
import com.example.ui.components.ActivityHistorySheetContent
import com.example.ui.components.BuyCryptoSheetContent
import com.example.ui.components.CategoryDetailSheetContent
import com.example.ui.components.DepositSheetContent
import com.example.ui.components.EarnMoreSheetContent
import com.example.ui.components.MenuDrawerSheetContent
import com.example.ui.components.NotificationsSheetContent
import com.example.ui.components.ReceiveMoneySheetContent
import com.example.ui.components.SendMoneySheetContent
import com.example.ui.components.SwapSheetContent
import com.example.ui.components.WalletHoldingsSheetContent
import com.example.ui.components.ZinePillToast
import com.example.ui.screens.ActionChooserScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.SpendingAnalyticsScreen
import com.example.ui.theme.AlphaBankingTheme
import com.example.ui.theme.AlphaDarkSurface
import com.example.ui.theme.AlphaWhite
import com.example.viewmodel.AlphaBankingViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlphaBankingApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphaBankingApp(
    viewModel: AlphaBankingViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isDarkScreen = uiState.currentScreen != AlphaScreen.HOME_DASHBOARD
    val view = LocalView.current
    val haptics = LocalHapticFeedback.current
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current

    // Sync system status/navigation bar icon colors with dark vs light screens
    SideEffect {
        val window = (view.context as? Activity)?.window ?: return@SideEffect
        val controller = WindowCompat.getInsetsController(window, view)
        controller.isAppearanceLightStatusBars = !isDarkScreen
        controller.isAppearanceLightNavigationBars = !isDarkScreen
    }

    // Back handler pops active modal sheet first, then navigates across screens
    BackHandler(enabled = uiState.activeSheet != ActiveSheet.None || uiState.currentScreen != AlphaScreen.ACTION_CHOOSER) {
        viewModel.navigateBack()
    }

    AlphaBankingTheme(darkTheme = isDarkScreen) {
        Box(modifier = Modifier.fillMaxSize()) {
            AnimatedContent(
                targetState = uiState.currentScreen,
                transitionSpec = {
                    val forward = targetState.ordinal >= initialState.ordinal
                    if (forward) {
                        (slideInHorizontally(tween(320)) { it / 3 } + fadeIn(tween(240))) togetherWith
                            (slideOutHorizontally(tween(280)) { -it / 4 } + fadeOut(tween(180)))
                    } else {
                        (slideInHorizontally(tween(320)) { -it / 3 } + fadeIn(tween(240))) togetherWith
                            (slideOutHorizontally(tween(280)) { it / 4 } + fadeOut(tween(180)))
                    }
                },
                label = "alpha_screen_transition"
            ) { screen ->
                when (screen) {
                    AlphaScreen.ACTION_CHOOSER -> {
                        ActionChooserScreen(
                            onDepositClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.openSheet(ActiveSheet.Deposit)
                            },
                            onBuyCryptoClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.openSheet(ActiveSheet.BuyCrypto)
                            },
                            onSwapClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.openSheet(ActiveSheet.Swap)
                            },
                            onSendMoneyClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.openSheet(ActiveSheet.SendMoney)
                            },
                            onStartJourneyClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.navigateTo(AlphaScreen.HOME_DASHBOARD)
                            }
                        )
                    }

                    AlphaScreen.HOME_DASHBOARD -> {
                        HomeDashboardScreen(
                            uiState = uiState,
                            onAvatarClick = { viewModel.openSheet(ActiveSheet.WalletHoldings) },
                            onNotificationsClick = { viewModel.openSheet(ActiveSheet.Notifications) },
                            onMenuClick = { viewModel.openSheet(ActiveSheet.MenuDrawer) },
                            onToggleBalanceVisibility = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.toggleBalanceVisibility()
                            },
                            onToggleCardFreeze = {
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.toggleCardFreeze()
                            },
                            onCopyCardNumber = {
                                clipboard.setText(AnnotatedString("4532 8810 2026 9410"))
                                viewModel.showToast("Simulated card # copied!")
                            },
                            onSmileyTap = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.showToast("Keep stacking smart!")
                            },
                            onOpenSpendingClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.navigateTo(AlphaScreen.SPENDING_ANALYTICS)
                            },
                            onReceiveClick = { viewModel.openSheet(ActiveSheet.ReceiveMoney) },
                            onSendClick = { viewModel.openSheet(ActiveSheet.SendMoney) },
                            onSwapClick = { viewModel.openSheet(ActiveSheet.Swap) },
                            onEarnMoreClick = { viewModel.openSheet(ActiveSheet.EarnMore) }
                        )
                    }

                    AlphaScreen.SPENDING_ANALYTICS -> {
                        SpendingAnalyticsScreen(
                            uiState = uiState,
                            onBackClick = { viewModel.navigateTo(AlphaScreen.HOME_DASHBOARD) },
                            onHistoryClick = { viewModel.openSheet(ActiveSheet.ActivityHistory) },
                            onSliceTap = { id ->
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.selectSpendingCategory(id)
                            },
                            onCategoryRowClick = { id ->
                                viewModel.openCategoryDetail(id)
                            },
                            onViewActivityClick = { viewModel.openSheet(ActiveSheet.ActivityHistory) }
                        )
                    }
                }
            }

            // Active Zine Modal Bottom Sheet
            val sheet = uiState.activeSheet
            if (sheet != ActiveSheet.None) {
                val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                ModalBottomSheet(
                    onDismissRequest = { viewModel.closeSheet() },
                    sheetState = sheetState,
                    containerColor = AlphaDarkSurface,
                    contentColor = AlphaWhite,
                    shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                ) {
                    when (sheet) {
                        ActiveSheet.Deposit -> DepositSheetContent(
                            currentBalance = uiState.balance,
                            onConfirmDeposit = { amt, src ->
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.deposit(amt, src)
                            }
                        )
                        ActiveSheet.BuyCrypto -> BuyCryptoSheetContent(
                            currentBalance = uiState.balance,
                            onConfirmBuy = { asset, usd ->
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.buyCrypto(asset, usd)
                            }
                        )
                        ActiveSheet.Swap -> SwapSheetContent(
                            uiState = uiState,
                            onConfirmSwap = { from, to, usd ->
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.swapAssets(from, to, usd)
                            }
                        )
                        ActiveSheet.SendMoney -> SendMoneySheetContent(
                            contacts = uiState.contacts,
                            currentBalance = uiState.balance,
                            onConfirmSend = { contact, amt, note ->
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.sendMoney(contact, amt, note)
                            }
                        )
                        ActiveSheet.ReceiveMoney -> ReceiveMoneySheetContent(
                            onCopyHandle = {
                                clipboard.setText(AnnotatedString("@alpha.you"))
                                viewModel.showToast("Copied @alpha.you!")
                            },
                            onSimulateReceive = { amt ->
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.simulateReceiveMoney(amt)
                            }
                        )
                        ActiveSheet.EarnMore -> EarnMoreSheetContent(
                            uiState = uiState,
                            onToggleBoost = {
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.toggleEarnBoost()
                            }
                        )
                        ActiveSheet.Notifications -> NotificationsSheetContent(
                            uiState = uiState,
                            onMarkAllRead = { viewModel.markAllNotificationsRead() }
                        )
                        ActiveSheet.ActivityHistory -> ActivityHistorySheetContent(
                            transactions = uiState.transactions
                        )
                        is ActiveSheet.CategoryDetail -> CategoryDetailSheetContent(
                            categoryId = sheet.categoryId,
                            uiState = uiState,
                            onAddSimulatedPurchase = { label, amt ->
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.addSimulatedPurchase(sheet.categoryId, label, amt)
                            }
                        )
                        ActiveSheet.MenuDrawer -> MenuDrawerSheetContent(
                            uiState = uiState,
                            onNavigate = { viewModel.navigateTo(it) },
                            onOpenWallet = { viewModel.openSheet(ActiveSheet.WalletHoldings) },
                            onResetDemo = { viewModel.resetDemoData() }
                        )
                        ActiveSheet.WalletHoldings -> WalletHoldingsSheetContent(uiState = uiState)
                        ActiveSheet.None -> Unit
                    }
                }
            }

            // Floating Zine Confirmation Toast
            AnimatedVisibility(
                visible = uiState.toastMessage != null,
                enter = fadeIn(tween(180)) + slideInVertically(initialOffsetY = { it / 2 }),
                exit = fadeOut(tween(180)) + slideOutVertically(targetOffsetY = { it / 2 }),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(bottom = 22.dp, start = 24.dp, end = 24.dp)
            ) {
                uiState.toastMessage?.let { msg ->
                    ZinePillToast(message = msg)
                }
            }
        }
    }
}
