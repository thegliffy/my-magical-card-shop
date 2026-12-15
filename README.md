# 🃏 My Magical Card Shop

A single-file TCG card-shop tycoon that runs on **real Magic: The Gathering data**. Every card you rip, stock, and sell is a real card from a real set, priced at its live Scryfall USD value.

Buy wholesale, stock your shelves, open packs, and let simulated customers haggle with the market — all in one HTML file (plus an Android WebView APK).

## Features

- **Real cards, real prices** — packs pull from the live Scryfall API, filtered to the correct set *and* rarity for every slot. Singles are tracked at live market value with ▲▼ deltas and a refresh button that re-shops your whole inventory against today's prices.
- **Research-accurate product line (Dec 2026 US MSRPs)** — Play Booster Displays (30), Collector Booster Displays (12), Bundles (9 packs + promo), Commander Decks, with Universes Beyond sets carrying premium pricing. Wholesale = MSRP × 0.85.
- **Real pack internals** — Play packs follow the Wizards slot spec (7 commons, 3 uncommons, rare-or-mythic at 12.5%, land slot, non-foil wildcard, guaranteed foil wildcard, token/art). Collector packs: 15 cards, 12+ foils, 5 rares+, 1-in-300 god pack.
- **Shelf capacity & upgrades** — sealed shelf, unit shelf, singles shelf, bulk bin, glass display case (+5%), the vault (+10%), plus store-size levels that grow everything. Overflow quick-sells at 90%.
- **Adjustable bulk bin** — set a price threshold; any ripped card under it auto-files into the bin, and price refreshes re-home cards as they cross the line.
- **Top-down store view** — a walkable canvas shop: tap shelves to assign product & price, tap crates to order stock, tap the counter to rip. Customers arrive on a timer with limited wallets and **value sense** — they'll pay a little over market, but significant overpricing sends them walking (unless it's the one thing they crave).
- **Tabs** — Store · Overview · Buying · Selling · Ripping. Progress persists in localStorage.

## Run it

Just open `index.html` in a browser — or serve it (recommended, some embedded webviews sandbox `fetch()` on `file://`):

```bash
npx serve .          # or: python3 -m http.server 8000
```

Then open `http://localhost:8000/`.

## Android

`android/DeckDollar-v3.5-debug.apk` is a WebView-wrapper build (the game is bundled and served from the `appassets.androidplatform.net` https origin, so API calls and localStorage behave like a normal site). Debug-signed; install directly.

## Data & credits

- Card data, art, and prices: [Scryfall API](https://scryfall.com/docs/api) (CC-by-NC 4.0 imagery)
- Product specs & 2026 MSRPs: researched from TCGreleases, Draftsim, Vice, and TradeMatches coverage of the 2026 product line
- All prices in USD, live at play time

*Made by thegliffy.*
