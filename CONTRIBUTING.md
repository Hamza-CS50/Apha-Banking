# Contributing to Alpha Banking

Thank you for helping make **Alpha Banking** even sharper! We treat every screen, transition, and sticker like a flagship product detail.

## Ways to Contribute
- **Bug Reports** — Open an issue with device model, Android version, and clear steps to reproduce.
- **Product Enhancements** — Suggest new simulated flows, animations, or kid-friendly banking polish.
- **Design & Accessibility** — Help refine contrast, TalkBack descriptions, font scaling, and motion feel.

## Development Workflow

1. Fork the repository and create a focused branch:
   ```bash
   git checkout -b feat/your-feature-name
   ```
2. Build and verify your changes compile cleanly:
   ```bash
   ./gradlew :app:assembleDebug
   ```
3. Commit with concise, descriptive messages (e.g. `feat: add recurring allowance simulator`).
4. Open a Pull Request describing **what changed**, **why**, and include before/after screenshots for any UI updates.

## Product & Design Standards
- **Stay True to the Zine Palette:** Reuse semantic tokens from `ui/theme/Color.kt` (`AlphaLime`, `AlphaPurple`, `AlphaDarkBg`, `AlphaLightBg`, category accents) instead of hardcoded colors inside Composables.
- **Respect Local Typography:** Keep fonts bundled locally in `app/src/main/res/font/`. Do not introduce runtime downloadable font dependencies.
- **Accessibility First:** Preserve `contentDescription` labels, `Modifier.testTag(...)` identifiers, and minimum `48.dp` touch targets on every interactive control.
- **Zero Unnecessary Permissions:** Keep the app permission-free and simulated so anyone can build and explore safely.
- **Modular Code:** Keep individual source files crisp, readable, and focused under ~500 lines.

## Code of Conduct
All contributors are expected to follow our [Code of Conduct](CODE_OF_CONDUCT.md).
