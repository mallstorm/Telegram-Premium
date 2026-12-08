# Polygon 727139

Scope: Polygon shell only, follow-up to the Contacts, Cloud, Settings and Interface screenshots. The established layout and routes stay in place. Cloud theme changes are view-layer only; no edits to accounts, sync, vault, downloads, storage or routes. Classic and Modern retain their palettes and behaviors.

- Pass the Polygon resource provider into the native contacts section backgrounds, row cells and headers. Keep the interface chooser in independently tinted cards.
- Match Cloud search, tiles and unlock chrome to the shell. Keep actual media pixels, wallpaper choices and server-provided content unchanged.
- Give the settings hub a Polygon name and version footer. Omit the upstream Help block and its FAQ/search results in Polygon. Keep other shell labels and legal files unchanged.
- Keep the compact tab strip static. Skip the redundant live glass capture in Contacts, Settings and the tab strip; reuse the Polygon settings fragment across tabs. Tab taps use a 150 ms transition; whole-shell horizontal swipes no longer change the bottom tab. Local swipes are unchanged.

## Verification

`python3 scripts/verify_polygon.py` checks 31 text/background combinations and source wiring. Real-device acceptance: start with the green theme that exposed the mixed surfaces, open Contacts, Cloud, Interface, Settings, Profile, Media, Chats/Stories and Center; verify contrast and tap navigation. Scroll Contacts vertically, swipe a chat locally, rapidly tap bottom tabs and confirm no unwanted tab changes. Switch both legacy shells and confirm their old presentations stay available. The source contrast test is not a device performance benchmark.
