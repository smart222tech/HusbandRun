# Changelog

## 2026-12-23
- Added product roadmap and iteration definition-of-done.
- Added German, Russian, and English Google Play listing drafts.
- Added Google Play Console release checklist.
- Added privacy-policy preparation checklist.
- Added a development landing page and GitHub Pages deployment workflow.
- Added Android CI documentation and consolidated build responsibility in `.github/workflows/android.yml`.
- Removed empty/redundant workflow files that produced failed or misleading runs.
- Verified GitHub Actions Android debug APK build and artifact upload succeeded.

> Debug APK success does not imply a release-signed AAB or a Play-ready build.

## Gameplay update
- Added automatic pause when the app is sent to the background or the page is hidden, preventing the runner from continuing while the player switches apps.
