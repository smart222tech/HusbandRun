# Changelog

## Build 007 — 1.4.3
- Preserve collected coins and best combo when restarting or returning to the menu during a run.
- Reuse the same reward accounting on game over to avoid double counting after a continue.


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

## Build 008 — 1.4.4
- Widen camera view (0.88 zoom), reduce starting speed to 250, and smooth acceleration to 2.5/s (cap 390).
- Preserve existing local storage and reward accounting.


## Build 009 — 1.4.5
- Fix startup failure caused by `speed` referencing `START_SPEED` before the `const` declaration was initialized.
- Move camera and speed constants before dependent state initialization.
- Add CI validation for the embedded game script syntax and startup constant ordering.
- Preserve Build 008 camera, speed, gameplay, and local progress behavior.


## Build 010 — 1.4.6
- Further zoom out the camera to 0.70 and enlarge obstacle artwork.
- Add prominent localized object names and clear action prompts: jump, keep running, or collect.
- Slow the opening pace (210 start speed, 2.0/s acceleration, 350 cap) and space obstacles farther apart for readable reaction time.
- Rework running animation with alternating arm/leg motion and clearer foot placement.
- Add a comic slap reaction: head squash/stretch enlargement, wide eyes, shocked mouth, and animated impact rays.
- Preserve existing local save keys, player selections, rewards, and progression.
