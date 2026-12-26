# Security Policy

## Product Scope & Simulation Notice

**Alpha Banking** is a **simulated interactive banking product**. It does **not**:
- Connect to live bank accounts, payment networks, or cryptocurrency exchanges
- Process, hold, or transmit real money or financial credentials
- Request dangerous Android runtime permissions (camera, storage, location, contacts, etc.)
- Store personal financial data on external servers

All balances (`$12,420.20`), card numbers (`4532 8810 2026 9410`), contacts, crypto holdings, and transactions are synthetic sample values generated in-memory for product exploration and can be reset anytime via the menu.

## Reporting a Vulnerability

If you discover a security or privacy issue in the repository, build configuration, or dependencies:

1. **Do not** open a public issue with exploit details.
2. Submit a private report via **GitHub Security Advisories** (`Security` tab → `Report a vulnerability`).
3. Include a clear description, affected file or component, and steps to reproduce.

We aim to acknowledge reports within **48 hours** and share a remediation timeline promptly.

## Key Security Practices
- Never commit API keys, signing keystores, passwords, or `.env` files containing live credentials.
- Keep Gradle dependencies up to date and remove unused libraries/permissions.
- Maintain strict input validation on all numeric and text fields.
