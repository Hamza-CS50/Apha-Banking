<div align="center">

<img src="docs/assets/app-icon.png" alt="Alpha Banking App Icon" width="112" />

# Alpha Banking

**Smart banking for kids — bold, playful, and built like a zine.**

An interactive Android fintech product experience featuring a tilted acid-lime **ALPHA** card, halftone collage artwork, spring-physics animations, and live simulated banking flows.

<p>
  <img src="https://img.shields.io/badge/Platform-Android-E3FE51?style=for-the-badge&logo=android&logoColor=111111" alt="Android" />
  <img src="https://img.shields.io/badge/Kotlin-2.4-BC6CFF?style=for-the-badge&logo=kotlin&logoColor=111111" alt="Kotlin" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-121212?style=for-the-badge&logo=jetpackcompose&logoColor=E3FE51" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Design-Material%203-F038B2?style=for-the-badge" alt="Material 3" />
  <img src="https://img.shields.io/badge/Release-v1.0.0-7BC4FA?style=for-the-badge" alt="Release v1.0.0" />
  <img src="https://img.shields.io/badge/License-MIT-FFFFFF?style=for-the-badge&logoColor=111111" alt="MIT License" />
</p>

<p>
  <a href="#-screens"><strong>Screens</strong></a> ·
  <a href="#-product-features"><strong>Features</strong></a> ·
  <a href="#-design-system"><strong>Design System</strong></a> ·
  <a href="#-architecture"><strong>Architecture</strong></a> ·
  <a href="#-getting-started"><strong>Getting Started</strong></a> ·
  <a href="CHANGELOG.md"><strong>Changelog</strong></a>
</p>

<br />

<img src="docs/screenshots/hero-showcase.png" alt="Alpha Banking three-screen product showcase" width="100%" />

</div>

---

## ✨ Meet Alpha Banking

Finance apps don't have to look like spreadsheets. **Alpha Banking** reimagines smart banking for kids as a high-energy neo-brutalist collage—combining tactile stickers, bold typography, and effortless money interactions in a single fluid Android product.

> **Interactive Product Simulation:** All balances, card credentials, APY yields, crypto holdings, and transactions run purely in-memory with zero real funds or external accounts required. Reset back to the launch baseline anytime from the in-app menu.

---

## 📱 Screens

<table>
  <tr>
    <td align="center" width="33.3%">
      <img src="docs/screenshots/01-action-chooser.png" alt="What do you want to do today screen" width="100%" />
      <br />
      <strong>1. Action Deck</strong>
      <br />
      <sub>Dark matte launch canvas with staggered spring cards for <em>Deposit</em>, <em>Buy Crypto</em>, <em>Swap</em>, and <em>Send Money</em>.</sub>
    </td>
    <td align="center" width="33.3%">
      <img src="docs/screenshots/02-home-dashboard.png" alt="Alpha Banking home dashboard screen" width="100%" />
      <br />
      <strong>2. Home & Card</strong>
      <br />
      <sub>Crisp light dashboard showcasing the tilted 3D-flippable <strong>ALPHA</strong> card, balance privacy toggle, quick actions, and 3% APY promo banner.</sub>
    </td>
    <td align="center" width="33.3%">
      <img src="docs/screenshots/03-spending-analytics.png" alt="Your Spending donut chart screen" width="100%" />
      <br />
      <strong>3. Your Spending</strong>
      <br />
      <sub>Interactive 5-segment animated donut chart with category drill-downs, trend badge, and filterable activity history.</sub>
    </td>
  </tr>
</table>

<sub><em>Note: The studio concept mockup above shows the original layout blueprint (branded <code>KA$H</code> on the card). The compiled Android product features full <strong>ALPHA</strong> card branding alongside exact action labels, colors, typography, and starting balances.</em></sub>

---

## 🚀 Product Features

### Interactive Launch Deck
- Staggered spring-in choreography across four color-blocked action slabs (**Deposit**, **Buy Crypto**, **Swap**, **Send Money**).
- Custom torn-tape stickers, hand-drawn sparkles, floating **BTC / ETH** swap pills, and pulsing **START YOUR JOURNEY →** action cue.

### Tilted `ALPHA` Card & Dashboard
- **3D Card Flip:** Tap the card to flip smoothly and reveal simulated card number, expiry, CVV, one-tap copy, and an instant **Freeze / Unfreeze** switch.
- **Playful Collage Stickers:** Tap the floating smiley sticker for spring-physics wobble feedback, or tap **SMALL STEPS BIG FREEDOM** to jump straight into spending analytics.
- **Balance Privacy:** Hide or reveal `$12,420.20` and earned rewards (`$100`) with a single eye toggle.
- **Earn More (3% APY):** Interactive projection slider inside the purple cat banner lets kids explore annual yield and activate a `+5.00` welcome bonus.

### Full Simulated Money Flows
| Action | What It Does |
| :--- | :--- |
| **Deposit** | Quick preset top-ups (`+$25` to `+$500`) from Allowance, Piggy Vault, or Debit Card — updates Home balance and activity log immediately. |
| **Buy Crypto** | Live simulated **BTC** and **ETH** conversion calculator with holdings updates. |
| **Swap** | Flip between **USD**, **BTC**, and **ETH** with an animated swap badge and zero-fee preview math. |
| **Send Money** | Choose playful contacts (`Maya`, `Leo`, `Zoe`, `Sam`), add a note, and send simulated transfers with balance & freeze guards. |
| **Receive** | Stylized zine QR card, copyable `@alpha.you` tag, and one-tap incoming transfer simulator. |

### Spending Analytics & Activity
- **Animated Donut Chart:** Tap any colored slice (`Transport`, `Food`, `Shopping`, `Travel`, `Other`) to expand it and morph the center readout dynamically.
- **Live Category Drill-Downs:** Log quick simulated purchases inside any category and watch totals, percentages, and the donut ring recalculate in real time.
- **Alerts & Filterable History:** Unread purple notification dot clears when marked read; filter transactions by **All**, **In**, **Out**, or **Crypto**.
- **Edge-to-Edge Polish:** System status bar and navigation bar icon contrast adapt automatically between dark and light screens.

---

## 🎨 Design System

<div align="center">
  <img src="docs/assets/artwork-showcase.png" alt="Alpha Banking custom halftone collage artwork kit" width="100%" />
</div>

<br />

### Color Palette

| Role | Swatch | Hex | Usage |
| :--- | :---: | :--- | :--- |
| **Dark Canvas** | ![](https://placehold.co/18x18/121212/121212.png) | `#121212` | Action Deck & Spending Analytics background |
| **Light Canvas** | ![](https://placehold.co/18x18/F6F6F8/F6F6F8.png) | `#F6F6F8` | Home Dashboard background |
| **Acid Lime** | ![](https://placehold.co/18x18/E3FE51/E3FE51.png) | `#E3FE51` | `ALPHA` card, Deposit slab, Transport slice, primary CTAs |
| **Electric Purple** | ![](https://placehold.co/18x18/BC6CFF/BC6CFF.png) | `#BC6CFF` | Swap slab, Earn More banner, torn tape stickers, Shopping slice |
| **Hot Magenta** | ![](https://placehold.co/18x18/F038B2/F038B2.png) | `#F038B2` | Food category accent |
| **Warm Amber** | ![](https://placehold.co/18x18/FA9F42/FA9F42.png) | `#FA9F42` | Travel category accent |
| **Sky Blue** | ![](https://placehold.co/18x18/7BC4FA/7BC4FA.png) | `#7BC4FA` | Other category accent |

### Typography
Bundled locally inside `res/font/` for crisp offline rendering:
- **Archivo Black** — Headlines, hero balances, `ALPHA` card wordmark, promo banners.
- **Caveat** — Expressive handwritten script (*`today?`*, `Top up` doodle).
- **Plus Jakarta Sans** — Body copy, category rows, chips, buttons, and sticker micro-copy.

### Motion Language
- Staggered spring reveals (`dampingRatio = MediumBouncy`) on launch.
- `graphicsLayer { rotationY }` 3D flip on the **ALPHA** card with tactile haptics.
- `animateFloatAsState` sweep arc animations on the spending donut chart.
- Cross-slide screen transitions with light/dark system bar polarity switching.

---

## 🧱 Architecture

Alpha Banking uses a clean, single-source-of-truth **MVVM + Compose** architecture backed by reactive `StateFlow`:

```text
┌─────────────────────────────────────────────────────────────────┐
│                    Alpha Banking (Jetpack Compose)              │
│  ┌──────────────────┐  ┌──────────────────┐  ┌───────────────┐  │
│  │  ActionChooser   │  │  HomeDashboard   │  │   Spending    │  │
│  │   (Dark Theme)   │─▶│  (Light Theme)   │─▶│  Analytics    │  │
│  │  Launch Deck     │◀─│  ALPHA Card      │◀─│ (Dark Theme)  │  │
│  └────────┬─────────┘  └────────┬─────────┘  └──────┬────────┘  │
│           └─────────────────────┼───────────────────┘           │
│                                 ▼                               │
│         Modal Bottom Sheets · Haptics · Zine Toast Pills        │
└─────────────────────────────────┬───────────────────────────────┘
                                  ▼
┌─────────────────────────────────────────────────────────────────┐
│                AlphaBankingViewModel (StateFlow)                │
│  Balances · Card Freeze · APY Boost · Crypto Holdings ·         │
│  5 Spending Categories · Activity Log · Notifications           │
└─────────────────────────────────────────────────────────────────┘
```

### Tech Stack
- **Language:** Kotlin 2.4
- **UI:** Jetpack Compose + Material Design 3 + Custom `Canvas` / `Shape` collage chrome
- **State:** `ViewModel` + `MutableStateFlow` + `collectAsStateWithLifecycle`
- **Media:** Coil Compose (async local drawable rendering) + custom adaptive launcher icon
- **Fonts:** Local bundled static TTFs (`Archivo Black`, `Caveat`, `Plus Jakarta Sans`)
- **Compatibility:** Android 7.0 (`minSdk 24`) through Android `targetSdk 37`

---

## 🛠️ Getting Started

### Prerequisites
- **Android Studio** (latest stable with AGP 9.x & JDK 11+)
- Android device or emulator running API 24+

### Build & Run
```bash
# 1. Clone the repository
git clone https://github.com/<your-username>/alpha-banking.git
cd alpha-banking

# 2. Build the debug APK
./gradlew :app:assembleDebug

# 3. Run unit tests
./gradlew :app:testDebugUnitTest
```

> Open the project directly in **Android Studio** and press **Run** (`Shift + F10`) to explore every flow immediately—no API keys, login setup, or external backend configuration required.

---

## 📚 Documentation

| Document | Purpose |
| :--- | :--- |
| [`CHANGELOG.md`](CHANGELOG.md) | Product release notes and version history |
| [`CONTRIBUTING.md`](CONTRIBUTING.md) | Guidelines for contributing features, fixes, and design updates |
| [`SECURITY.md`](SECURITY.md) | Security practices, privacy posture, and disclosure policy |
| [`CODE_OF_CONDUCT.md`](CODE_OF_CONDUCT.md) | Community expectations and standards |
| [`LICENSE`](LICENSE) | MIT License terms |

---

## 📄 License

Distributed under the **MIT License**. See [`LICENSE`](LICENSE) for full details.

<div align="center">
  <br />
  <sub>Built with bold colors, spring physics, and zero boring spreadsheets.</sub>
</div>
