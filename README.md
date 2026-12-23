# Husband, Run! (MuzhBegi)

A colorful anime/chibi comedy runner project by PVUL.

## Repository map
- `docs/ROADMAP.md` — product roadmap and iteration acceptance criteria.
- `docs/PLAY-CONSOLE-CHECKLIST.md` — Google Play release checklist.
- `docs/PAGES-SETUP.md` — one-time GitHub Pages setup.
- `store-listing/` — German, Russian, and English listing drafts.
- `privacy-policy/` — privacy-policy audit checklist (not a publishable policy).
- `site/` — development landing page.
- `.github/workflows/` — CI and Pages deployment workflows.
- `CHANGELOG.md` — repository changes.

## Current development status
The repository currently has planning, store-copy drafts, a development landing page, and workflow configuration. The Android Gradle project and verified gameplay build still need to be added/located before APK/AAB builds, gameplay screenshots, a final privacy policy, or Play release can be claimed.

## Build status
No successful Android build is claimed yet. The Android CI workflow checks for a Gradle wrapper and reports a clear skip if the Android project is not present.

## Next steps
1. Add or restore the complete Android source project and Gradle wrapper.
2. Confirm the application ID from the Gradle configuration before creating the Play Console app.
3. Run CI and fix compile/test failures.
4. Capture real screenshots from a tested build.
5. Audit SDKs, permissions, and network behavior; then finalize privacy policy and Data safety declarations.
6. Prepare a release-signed AAB using protected signing secrets or Play App Signing.
