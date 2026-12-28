# Husband, Run! — Roadmap

## Product direction
A polished anime/chibi comedy endless-runner for Android. The player controls the husband, dodges everyday obstacles, collects gifts and bonuses, and progresses through family-themed locations. The target feel is a cohesive, responsive arcade game rather than a rough prototype.

## Release principles
- Do not advertise features that are not implemented in the shipped build.
- Keep gameplay readable on small screens; prioritize clear silhouettes, early obstacle cues, fair reaction windows and accessible touch controls.
- Preserve offline play for the core run loop, including locally bundled music and sound effects.
- Save progress locally and handle app restarts safely.
- Keep privacy disclosures aligned with actual SDKs, permissions, analytics, ads and network behavior.
- Work in controlled build cycles; preserve stable mechanics and verify every change.

## Completed milestone — Build 014 / 1.5.0 Audio overhaul
- [x] Replace all procedural background music with real CC0 Hugging Face compositions.
- [x] Add a dedicated menu theme and four selectable gameplay tracks.
- [x] Bundle music locally for offline playback.
- [x] Add independent persistent music and SFX volume sliders.
- [x] Verify CI downloads, JavaScript checks, APK and AAB (run 147 succeeded).
- [ ] Listen to every track and verify seamless looping on a physical Android device.
- [ ] Verify custom music import, volume persistence and airplane-mode playback.

## Completed milestone — Build 015 / 1.5.1 Visual polish
- [ ] Unify character, obstacle, environment and effect styling.
- [x] Improve background depth with animated cloud layers and floor shading.
- [ ] Improve impact, jump, landing and dodge animation timing.
- [x] Improve HUD contrast, hierarchy and responsive typography.
- [x] Add obstacle approach cues with action prompts and estimated time-to-contact.
- [ ] Verify the game remains readable at common Android resolutions and aspect ratios on physical devices.

## Current milestone — Build 016 / 1.5.2 Offline SFX and feedback
- [ ] Tune obstacle spacing and reaction windows against measured play sessions.
- [ ] Balance speed progression and difficulty ramp.
- [x] Add dedicated whistle and fanfare cues for boss warnings and major rewards.
- [ ] Review collision fairness, double-jump behavior and boss encounter pacing.
- [x] Add distinct audio feedback to mission completion and boss success; preserve the slap defeat cue.

## Later milestones
### 1.6 — Rewards and progression
- Coins, collectible gifts, score multipliers.
- Local achievements and high-score persistence.
- Reward shop only after balancing and UI testing.

### 1.7 — Family events
- Short event encounters involving family characters.
- Comic reactions and optional story prompts.
- Avoid disruptive or confusing paywalls.

### 1.8 — Customization
- Unlockable outfits and cosmetic accessories.
- Preview and equip flow.
- Keep gameplay balance independent of paid cosmetics.

### 1.9 — Release hardening
- Crash and lifecycle testing.
- Small-screen and tablet layout checks.
- Accessibility, localization, performance and battery review.
- Play policy and data-safety audit based on actual implementation.

## Definition of done for each iteration
1. Code changes committed with a clear message.
2. Build/test result recorded; never claim a build passed unless CI confirms it.
3. Device QA results documented separately from CI.
4. Changelog and development status updated.
5. Next iteration risks and priorities documented.
