# Husband, Run! (MuzhBegi)

A colorful anime/chibi comedy runner for Android by PVUL.

## Repository map
- `app/src/main/assets/index.html` — HTML5 Canvas game, UI, animation, and gameplay logic.
- `app/src/main/java/com/pvul/husbandrun/MainActivity.kt` — Android WebView host.
- `app/src/main/AndroidManifest.xml` — Android app configuration.
- `app/build.gradle.kts` — application ID, SDK levels, and version.
- `docs/ROADMAP.md` — product roadmap and iteration acceptance criteria.
- `docs/PLAY-CONSOLE-CHECKLIST.md` — Google Play release checklist.
- `docs/PAGES-SETUP.md` — GitHub Pages setup notes.
- `store-listing/` — German, Russian, and English listing drafts.
- `privacy-policy/` — privacy-policy audit checklist (not a publishable policy).
- `site/` — development landing page.
- `.github/workflows/android.yml` — Android debug APK build.
- `.github/workflows/pages.yml` — GitHub Pages deployment.
- `CHANGELOG.md` — repository changes.

## Android configuration
- Application ID: `com.pvul.husbandrun`
- Version name: `1.4.6`
- Version code: `10`
- minSdk: 24
- targetSdk: 36
- compileSdk: 36

## Build 007 — 1.4.3
- Run rewards are saved on game over, restart, and menu exit.
- CI verification is required for the release AAB; see Actions.

## Verified status (2026-12-23)
- The Android APK workflow completed successfully on GitHub Actions; the debug APK artifact was uploaded.
- This verifies a debug APK build, not a release-signed AAB or Play-ready release.
- The Pages workflow previously failed at Configure Pages because the Pages site was not enabled/configured at that time. The repository owner has since enabled Pages; rerun the workflow to verify deployment.
- Store descriptions are drafts. Verify every feature against the release build before publishing.
- The privacy-policy folder contains an audit checklist, not a final legal policy.

## Next steps
1. Improve and test gameplay directly in `app/src/main/assets/index.html`.
2. Capture real screenshots from a tested build.
3. Audit SDKs, permissions, and network behavior; then finalize privacy policy and Data safety declarations.
4. Prepare a release-signed AAB using protected signing secrets or Play App Signing.

## Build 008 — 1.4.4
Camera zoom 0.88; starting speed 250, acceleration 2.5/s, maximum 390. Android versionCode 8. See Actions for signed AAB; signing requires existing upload-key secrets.


## Build 009 — 1.4.5
- Fixed startup crash: initialize gameplay constants before the state variables that use them.
- Added CI checks for inline game JavaScript syntax and constant initialization order.
- Camera and speed tuning from Build 008 are retained.


## Build 010 — 1.4.6
- Widen camera view from 0.88 to 0.70 (approximately 20% additional zoom-out relative to Build 009).
- Increase obstacle icons and add large, high-contrast localized name/action labels.
- Increase reaction windows with a slower initial speed (210), lower acceleration (2.0/s), a 350 speed cap, and wider obstacle spawn spacing.
- Redraw the runner's alternating arm and leg cycle; add exaggerated slap reaction with enlarged head, bulging eyes, shocked mouth, and comic impact rays.
- Preserve all local storage keys and existing progression systems.
