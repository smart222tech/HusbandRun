# Build report — Build 010

- Version: 1.4.6 (versionCode 10).
- Camera: 0.70 zoom factor (approximately 20% more zoomed out than 0.88).
- Gameplay: starting speed 210, acceleration 2.0/s, maximum speed 350; first obstacle delayed to 1.35s; subsequent spawn interval starts at 2.45s plus 0–0.55s variation and does not fall below 2.1s.
- Readability: obstacle artwork enlarged 27%; localized object-name cards and clear action prompts (JUMP / KEEP RUNNING / COLLECT) added.
- Animation: opposing arm swing and alternating bent-knee stride with visible shoes; slap reaction enlarges head, widens eyes, opens mouth, and displays impact rays/stars.
- Progression and localStorage keys intentionally unchanged.
- Automated JavaScript syntax and Android build: pending GitHub Actions.
- Device validation: pending; check camera framing, readability, obstacle reaction window, jump/keep-running semantics, and hit reaction on a physical phone.
- Release decision: do not upload until CI passes and the user approves the new gameplay feel.
