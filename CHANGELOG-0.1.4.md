# Banking Villagers 0.1.4 — Minecraft 1.12.2

- Added the optional remote-bank API used by Villager Link 0.1.9. Remote calls open the same personal account and validate the original living banker for the full session.
- Fixed client synchronization for bank cursor and slot updates, including normal clicks, right-click half stacks, shift-click transfers, and upgraded counts.
- Added zombie bankers, their spawn egg, rendering, and banker-profession preservation.
- Reworked village bank generation into an enable toggle plus a configurable per-village chance, with at most one bank location per generated village.
- Preserves existing bank contents, upgrades, account isolation, overflow withdrawal behavior, booths, and banker villagers.

Requires Minecraft 1.12.2, Forge 14.23.5.2860, and Java 8. Install on both the client and server. Villager Link 0.1.9 is optional.
