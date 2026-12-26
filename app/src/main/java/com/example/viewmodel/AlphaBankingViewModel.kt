package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.ActiveSheet
import com.example.model.AlphaScreen
import com.example.model.AlphaUiState
import com.example.model.ContactItem
import com.example.model.CryptoAsset
import com.example.model.SpendCategoryId
import com.example.model.TransactionItem
import com.example.model.TxType
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

class AlphaBankingViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AlphaUiState())
    val uiState: StateFlow<AlphaUiState> = _uiState.asStateFlow()

    private var toastJob: Job? = null
    private var txCounter = 100

    fun navigateTo(screen: AlphaScreen) {
        _uiState.update {
            it.copy(
                currentScreen = screen,
                activeSheet = ActiveSheet.None
            )
        }
    }

    fun navigateBack(): Boolean {
        val state = _uiState.value
        if (state.activeSheet != ActiveSheet.None) {
            closeSheet()
            return true
        }
        return when (state.currentScreen) {
            AlphaScreen.SPENDING_ANALYTICS -> {
                navigateTo(AlphaScreen.HOME_DASHBOARD)
                true
            }
            AlphaScreen.HOME_DASHBOARD -> {
                navigateTo(AlphaScreen.ACTION_CHOOSER)
                true
            }
            AlphaScreen.ACTION_CHOOSER -> false
        }
    }

    fun openSheet(sheet: ActiveSheet, navigateHomeFirst: Boolean = false) {
        _uiState.update {
            it.copy(
                currentScreen = if (navigateHomeFirst) AlphaScreen.HOME_DASHBOARD else it.currentScreen,
                activeSheet = sheet
            )
        }
    }

    fun closeSheet() {
        _uiState.update { it.copy(activeSheet = ActiveSheet.None) }
    }

    fun toggleBalanceVisibility() {
        _uiState.update { it.copy(isBalanceHidden = !it.isBalanceHidden) }
    }

    fun toggleCardFreeze() {
        val willFreeze = !_uiState.value.isCardFrozen
        _uiState.update { it.copy(isCardFrozen = willFreeze) }
        showToast(if (willFreeze) "ALPHA card frozen (simulated)" else "ALPHA card unfrozen!")
    }

    fun selectSpendingCategory(categoryId: SpendCategoryId?) {
        _uiState.update {
            val next = if (it.selectedCategory == categoryId) null else categoryId
            it.copy(selectedCategory = next)
        }
    }

    fun openCategoryDetail(categoryId: SpendCategoryId) {
        _uiState.update {
            it.copy(
                selectedCategory = categoryId,
                activeSheet = ActiveSheet.CategoryDetail(categoryId)
            )
        }
    }

    fun markAllNotificationsRead() {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { it.copy(isUnread = false) }
            )
        }
        showToast("All caught up!")
    }

    fun deposit(amount: Double, source: String = "Wallet Top Up") {
        if (amount <= 0.0) {
            showToast("Enter an amount above $0")
            return
        }
        val tx = TransactionItem(
            id = "tx_${++txCounter}",
            title = source,
            subtitle = "Deposit • Instant simulated",
            amountText = "+${formatCurrency(amount)}",
            isPositive = true,
            timestamp = "Just now",
            type = TxType.DEPOSIT
        )
        _uiState.update {
            it.copy(
                balance = it.balance + amount,
                transactions = listOf(tx) + it.transactions,
                activeSheet = ActiveSheet.None,
                currentScreen = AlphaScreen.HOME_DASHBOARD
            )
        }
        showToast("+${formatCurrency(amount)} added to ALPHA!")
    }

    fun buyCrypto(asset: CryptoAsset, usdAmount: Double) {
        val current = _uiState.value
        if (usdAmount <= 0.0) {
            showToast("Enter an amount above $0")
            return
        }
        if (usdAmount > current.balance) {
            showToast("Not enough balance for this buy")
            return
        }
        val units = usdAmount / asset.usdPrice
        val unitText = String.format(Locale.US, "%.4f %s", units, asset.symbol)
        val tx = TransactionItem(
            id = "tx_${++txCounter}",
            title = "Bought ${asset.symbol}",
            subtitle = "$unitText • Simulated",
            amountText = "-${formatCurrency(usdAmount)}",
            isPositive = false,
            timestamp = "Just now",
            type = TxType.BUY_CRYPTO
        )
        _uiState.update {
            it.copy(
                balance = it.balance - usdAmount,
                btcHoldings = if (asset == CryptoAsset.BTC) it.btcHoldings + units else it.btcHoldings,
                ethHoldings = if (asset == CryptoAsset.ETH) it.ethHoldings + units else it.ethHoldings,
                transactions = listOf(tx) + it.transactions,
                activeSheet = ActiveSheet.None,
                currentScreen = AlphaScreen.HOME_DASHBOARD
            )
        }
        showToast("Bought $unitText!")
    }

    fun swapAssets(from: CryptoAsset, to: CryptoAsset, usdEquivalent: Double) {
        if (from == to || usdEquivalent <= 0.0) {
            showToast("Pick two different assets")
            return
        }
        val s = _uiState.value
        if (from == CryptoAsset.USD && usdEquivalent > s.balance) {
            showToast("Insufficient USD balance")
            return
        }
        val fromUnits = usdEquivalent / from.usdPrice
        val toUnits = usdEquivalent / to.usdPrice
        if (from == CryptoAsset.BTC && fromUnits > s.btcHoldings) {
            showToast("Insufficient BTC holdings")
            return
        }
        if (from == CryptoAsset.ETH && fromUnits > s.ethHoldings) {
            showToast("Insufficient ETH holdings")
            return
        }

        val tx = TransactionItem(
            id = "tx_${++txCounter}",
            title = "Swapped ${from.symbol} → ${to.symbol}",
            subtitle = "${formatCurrency(usdEquivalent)} • Simulated",
            amountText = "Swap",
            isPositive = true,
            timestamp = "Just now",
            type = TxType.SWAP
        )

        _uiState.update { state ->
            val newUsd = state.balance +
                (if (to == CryptoAsset.USD) usdEquivalent else 0.0) -
                (if (from == CryptoAsset.USD) usdEquivalent else 0.0)
            val newBtc = (state.btcHoldings +
                (if (to == CryptoAsset.BTC) toUnits else 0.0) -
                (if (from == CryptoAsset.BTC) fromUnits else 0.0)).coerceAtLeast(0.0)
            val newEth = (state.ethHoldings +
                (if (to == CryptoAsset.ETH) toUnits else 0.0) -
                (if (from == CryptoAsset.ETH) fromUnits else 0.0)).coerceAtLeast(0.0)

            state.copy(
                balance = newUsd,
                btcHoldings = newBtc,
                ethHoldings = newEth,
                transactions = listOf(tx) + state.transactions,
                activeSheet = ActiveSheet.None,
                currentScreen = AlphaScreen.HOME_DASHBOARD
            )
        }
        showToast("Swapped ${from.symbol} → ${to.symbol}!")
    }

    fun sendMoney(contact: ContactItem, amount: Double, note: String) {
        val current = _uiState.value
        if (amount <= 0.0) {
            showToast("Enter an amount above $0")
            return
        }
        if (current.isCardFrozen) {
            showToast("Unfreeze your ALPHA card first")
            return
        }
        if (amount > current.balance) {
            showToast("Not enough balance to send")
            return
        }
        val subtitleText = if (note.isBlank()) "Sent to ${contact.handle}" else note.trim()
        val tx = TransactionItem(
            id = "tx_${++txCounter}",
            title = "Sent to ${contact.name}",
            subtitle = subtitleText,
            amountText = "-${formatCurrency(amount)}",
            isPositive = false,
            timestamp = "Just now",
            type = TxType.SEND
        )
        _uiState.update {
            it.copy(
                balance = it.balance - amount,
                transactions = listOf(tx) + it.transactions,
                activeSheet = ActiveSheet.None,
                currentScreen = AlphaScreen.HOME_DASHBOARD
            )
        }
        showToast("Sent ${formatCurrency(amount)} to ${contact.name}!")
    }

    fun addSimulatedPurchase(categoryId: SpendCategoryId, title: String, amount: Double) {
        if (amount <= 0.0) return
        val cleanTitle = title.trim().ifEmpty { "${categoryId.displayName} Purchase" }
        val tx = TransactionItem(
            id = "tx_${++txCounter}",
            title = cleanTitle,
            subtitle = "${categoryId.displayName} • ALPHA Card",
            amountText = "-${formatCurrency(amount)}",
            isPositive = false,
            timestamp = "Just now",
            type = TxType.SPEND,
            category = categoryId
        )
        _uiState.update { state ->
            val updatedCats = state.categories.map { cat ->
                if (cat.id == categoryId) cat.copy(amount = cat.amount + amount) else cat
            }
            val sumCats = updatedCats.sumOf { it.amount }.coerceAtLeast(1.0)
            val normalizedCats = updatedCats.map { cat ->
                cat.copy(percent = ((cat.amount / sumCats) * 100.0).roundToInt().coerceAtLeast(1))
            }
            state.copy(
                balance = (state.balance - amount).coerceAtLeast(0.0),
                spendingTotal = state.spendingTotal + amount,
                categories = normalizedCats,
                transactions = listOf(tx) + state.transactions
            )
        }
        showToast("+${formatCurrency(amount)} logged in ${categoryId.displayName}")
    }

    fun toggleEarnBoost() {
        val enabling = !_uiState.value.isEarnBoostActive
        _uiState.update { state ->
            state.copy(
                isEarnBoostActive = enabling,
                earnedRewards = if (enabling) state.earnedRewards + 5.0 else state.earnedRewards,
                transactions = if (enabling) {
                    listOf(
                        TransactionItem(
                            id = "tx_${++txCounter}",
                            title = "3% APY Boost Bonus",
                            subtitle = "Instant welcome perk",
                            amountText = "+$5.00",
                            isPositive = true,
                            timestamp = "Just now",
                            type = TxType.REWARD
                        )
                    ) + state.transactions
                } else state.transactions
            )
        }
        showToast(if (enabling) "3% APY Boost active! +$5 bonus" else "APY Boost paused")
    }

    fun simulateReceiveMoney(amount: Double) {
        val tx = TransactionItem(
            id = "tx_${++txCounter}",
            title = "Received from Friend",
            subtitle = "@alpha.you • Instant QR",
            amountText = "+${formatCurrency(amount)}",
            isPositive = true,
            timestamp = "Just now",
            type = TxType.RECEIVE
        )
        _uiState.update {
            it.copy(
                balance = it.balance + amount,
                transactions = listOf(tx) + it.transactions,
                activeSheet = ActiveSheet.None,
                currentScreen = AlphaScreen.HOME_DASHBOARD
            )
        }
        showToast("Received ${formatCurrency(amount)}!")
    }

    fun resetDemoData() {
        _uiState.value = AlphaUiState(currentScreen = AlphaScreen.HOME_DASHBOARD)
        showToast("Demo balances restored!")
    }

    fun showToast(message: String) {
        toastJob?.cancel()
        _uiState.update { it.copy(toastMessage = message) }
        toastJob = viewModelScope.launch {
            delay(2400L)
            _uiState.update { it.copy(toastMessage = null) }
        }
    }

    companion object {
        fun formatCurrency(value: Double): String {
            val nf = NumberFormat.getCurrencyInstance(Locale.US)
            return nf.format(abs(value))
        }

        fun splitCurrency(value: Double): Pair<String, String> {
            val formatted = String.format(Locale.US, "%,.2f", abs(value))
            val parts = formatted.split(".")
            val whole = "$${parts[0]}"
            val cents = ".${parts.getOrElse(1) { "00" }}"
            return whole to cents
        }
    }
}
