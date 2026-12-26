package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.SpendFood
import com.example.ui.theme.SpendOther
import com.example.ui.theme.SpendShopping
import com.example.ui.theme.SpendTransport
import com.example.ui.theme.SpendTravel

enum class AlphaScreen {
    ACTION_CHOOSER,
    HOME_DASHBOARD,
    SPENDING_ANALYTICS
}

enum class SpendCategoryId(
    val displayName: String,
    val color: Color,
    val initialAmount: Double,
    val initialPercent: Int
) {
    TRANSPORT("Transport", SpendTransport, 3240.50, 38),
    FOOD("Food", SpendFood, 1890.20, 24),
    SHOPPING("Shopping", SpendShopping, 1032.60, 13),
    TRAVEL("Travel", SpendTravel, 992.10, 13),
    OTHER("Other", SpendOther, 421.30, 5)
}

enum class CryptoAsset(val symbol: String, val displayName: String, val usdPrice: Double) {
    USD("USD", "US Dollar", 1.0),
    BTC("BTC", "Bitcoin", 94200.0),
    ETH("ETH", "Ethereum", 3280.0)
}

data class SpendingCategory(
    val id: SpendCategoryId,
    val amount: Double,
    val percent: Int
)

enum class TxType {
    DEPOSIT,
    SEND,
    RECEIVE,
    BUY_CRYPTO,
    SWAP,
    SPEND,
    REWARD
}

data class TransactionItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val amountText: String,
    val isPositive: Boolean,
    val timestamp: String,
    val type: TxType,
    val category: SpendCategoryId? = null
)

data class NotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val timeAgo: String,
    val isUnread: Boolean
)

data class ContactItem(
    val id: String,
    val name: String,
    val handle: String,
    val initials: String,
    val badgeColor: Color
)

sealed interface ActiveSheet {
    data object None : ActiveSheet
    data object Deposit : ActiveSheet
    data object BuyCrypto : ActiveSheet
    data object Swap : ActiveSheet
    data object SendMoney : ActiveSheet
    data object ReceiveMoney : ActiveSheet
    data object EarnMore : ActiveSheet
    data object Notifications : ActiveSheet
    data object ActivityHistory : ActiveSheet
    data object MenuDrawer : ActiveSheet
    data object WalletHoldings : ActiveSheet
    data class CategoryDetail(val categoryId: SpendCategoryId) : ActiveSheet
}

data class AlphaUiState(
    val currentScreen: AlphaScreen = AlphaScreen.ACTION_CHOOSER,
    val balance: Double = 12420.20,
    val earnedRewards: Double = 100.00,
    val isBalanceHidden: Boolean = false,
    val isCardFrozen: Boolean = false,
    val isEarnBoostActive: Boolean = false,
    val earnApyPercent: Double = 3.0,
    val btcHoldings: Double = 0.0185,
    val ethHoldings: Double = 0.4200,
    val spendingTotal: Double = 7683.21,
    val spendingTrendPercent: Int = 12,
    val selectedCategory: SpendCategoryId? = null,
    val categories: List<SpendingCategory> = defaultCategories(),
    val transactions: List<TransactionItem> = defaultTransactions(),
    val notifications: List<NotificationItem> = defaultNotifications(),
    val contacts: List<ContactItem> = defaultContacts(),
    val activeSheet: ActiveSheet = ActiveSheet.None,
    val toastMessage: String? = null
) {
    val unreadNotificationCount: Int
        get() = notifications.count { it.isUnread }
}

fun defaultCategories(): List<SpendingCategory> = SpendCategoryId.entries.map {
    SpendingCategory(id = it, amount = it.initialAmount, percent = it.initialPercent)
}

fun defaultContacts(): List<ContactItem> = listOf(
    ContactItem("c1", "Maya", "@maya.alpha", "MK", SpendFood),
    ContactItem("c2", "Leo", "@leo.plays", "LP", SpendTransport),
    ContactItem("c3", "Zoe", "@zoe.art", "ZA", SpendShopping),
    ContactItem("c4", "Sam", "@sam.dev", "SD", SpendOther)
)

fun defaultNotifications(): List<NotificationItem> = listOf(
    NotificationItem(
        id = "n1",
        title = "Rewards unlocked!",
        message = "Your ALPHA balance crossed $100 in earned rewards.",
        timeAgo = "2m ago",
        isUnread = true
    ),
    NotificationItem(
        id = "n2",
        title = "Weekly Allowance",
        message = "Deposit from Mom's Vault (+$45.00) settled.",
        timeAgo = "3h ago",
        isUnread = true
    ),
    NotificationItem(
        id = "n3",
        title = "Spending Recap",
        message = "Transport is your #1 category this month (38%).",
        timeAgo = "Yesterday",
        isUnread = false
    )
)

fun defaultTransactions(): List<TransactionItem> = listOf(
    TransactionItem(
        id = "t1",
        title = "Metro Ride Pass",
        subtitle = "Transport • ALPHA Card",
        amountText = "-$64.50",
        isPositive = false,
        timestamp = "Today, 9:18 AM",
        type = TxType.SPEND,
        category = SpendCategoryId.TRANSPORT
    ),
    TransactionItem(
        id = "t2",
        title = "Boba & Tacos Spot",
        subtitle = "Food • ALPHA Card",
        amountText = "-$18.40",
        isPositive = false,
        timestamp = "Today, 12:42 PM",
        type = TxType.SPEND,
        category = SpendCategoryId.FOOD
    ),
    TransactionItem(
        id = "t3",
        title = "Parent Allowance",
        subtitle = "Deposit • Instant top up",
        amountText = "+$150.00",
        isPositive = true,
        timestamp = "Yesterday",
        type = TxType.DEPOSIT
    ),
    TransactionItem(
        id = "t4",
        title = "Sneaker Drop Store",
        subtitle = "Shopping • ALPHA Card",
        amountText = "-$129.00",
        isPositive = false,
        timestamp = "Dec 23",
        type = TxType.SPEND,
        category = SpendCategoryId.SHOPPING
    ),
    TransactionItem(
        id = "t5",
        title = "City Bike Share",
        subtitle = "Transport • ALPHA Card",
        amountText = "-$12.00",
        isPositive = false,
        timestamp = "Dec 22",
        type = TxType.SPEND,
        category = SpendCategoryId.TRANSPORT
    ),
    TransactionItem(
        id = "t6",
        title = "Weekend Train Ticket",
        subtitle = "Travel • ALPHA Card",
        amountText = "-$84.20",
        isPositive = false,
        timestamp = "Dec 21",
        type = TxType.SPEND,
        category = SpendCategoryId.TRAVEL
    ),
    TransactionItem(
        id = "t7",
        title = "Swapped BTC → ETH",
        subtitle = "0.002 BTC to 0.057 ETH",
        amountText = "Swap",
        isPositive = true,
        timestamp = "Dec 20",
        type = TxType.SWAP
    ),
    TransactionItem(
        id = "t8",
        title = "Game Credits Pack",
        subtitle = "Other • ALPHA Card",
        amountText = "-$24.99",
        isPositive = false,
        timestamp = "Dec 19",
        type = TxType.SPEND,
        category = SpendCategoryId.OTHER
    ),
    TransactionItem(
        id = "t9",
        title = "Pizza Hangout",
        subtitle = "Food • Split with Maya",
        amountText = "-$32.50",
        isPositive = false,
        timestamp = "Dec 18",
        type = TxType.SPEND,
        category = SpendCategoryId.FOOD
    ),
    TransactionItem(
        id = "t10",
        title = "Rewards Payout",
        subtitle = "Monthly APY Bonus",
        amountText = "+$24.00",
        isPositive = true,
        timestamp = "Dec 15",
        type = TxType.REWARD
    )
)
