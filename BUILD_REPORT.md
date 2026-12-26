# Build report — Build 009

- Version: 1.4.5 (versionCode 9).
- Root cause: `speed=START_SPEED` ran before the `const START_SPEED` declaration, triggering a temporal-dead-zone `ReferenceError` and preventing event handlers from registering.
- Fix: moved all four gameplay constants above dependent state initialization.
- Preserved Build 008 camera zoom (0.88), starting speed (250), acceleration (2.5/s), maximum speed (390), and existing local storage keys.
- Added CI checks for inline JavaScript syntax and declaration ordering.
- CI result: pending.
- Physical-device smoke test: pending; verify menu button starts gameplay, jump input works, pause/restart work, and existing progress remains.
- Release decision: do not upload to Google Play until CI succeeds and device smoke test passes.
