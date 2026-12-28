# Changelog

## Build 012 — 1.4.8 — Offline CC0 sound effects
- Added locally bundled Hugging Face CC0 MP3 effects for jumping, landing, collisions, the wife's slap, glass break, coin pickup, and bonuses.
- Added a CI download step that retrieves the selected MP3s from the referenced dataset and verifies each file against its published SHA-256 before APK packaging.
- Added local audio playback routing with cloned Audio nodes for overlapping one-shot effects.
- Preserved the existing EFFECTS ON/OFF toggle and localStorage preference.
- Preserved the existing procedural background music, music toggle, track selection, and custom music flow.
- Retained synthesized Web Audio effects for unmapped event types.
- Bumped Android version to 1.4.8 (versionCode 12).

## Build 011 — 1.4.7
- Previous baseline for the offline audio integration.

## 2026-12-23
- Added product roadmap, localized store listing drafts, Play Console checklist, privacy-policy preparation checklist, and GitHub Pages setup.
- Added Android CI documentation and consolidated Android build responsibility in `.github/workflows/android.yml`.
- Added JavaScript syntax and startup-order regression checks.

> A successful debug APK build does not imply a release-signed AAB or a Play-ready release.
