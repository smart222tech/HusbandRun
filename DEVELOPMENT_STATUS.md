# Development status

Build 009 / 1.4.5: fixed the startup `ReferenceError` by moving `CAMERA_ZOOM`, `START_SPEED`, `MAX_SPEED`, and `SPEED_ACCEL` before the state declaration that initializes `speed`. Added CI checks for JavaScript syntax and constant initialization order. GitHub Actions and real-device smoke test are pending; do not upload until both are verified.
