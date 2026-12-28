# Husband, Run! — Roadmap

## Product direction
A colorful anime/chibi comedy endless-runner for Android. The player controls the husband, dodges everyday obstacles, collects gifts and bonuses, and progresses through family-themed locations.

## Release principles
- Do not advertise features that are not implemented in the shipped build.
- Keep gameplay readable on small screens; prioritize clear silhouettes, slower readable obstacle cues, and accessible touch controls.
- Preserve offline play for the core run loop, including locally bundled sound effects.
- Save progress locally and handle app restarts safely.
- Keep privacy disclosures aligned with actual SDKs, permissions, analytics, ads, and network behavior.

## Current milestone — 1.4.9 audio refinement
- [x] Add SFXMint Soft Giggle (CC0 1.0) to the successful airborne-dodge reaction.
- [x] Reduce the dodge effect playback volume to 0.58.
- [x] Keep all other event mappings and music controls unchanged.
- [ ] Verify CI download, audio validation, and APK build.
- [ ] Test dodge reaction volume and timing on a physical Android device.

## Previous milestone — 1.4.8 audio integration
- [x] Select CC0 MP3s for jump, land, impact, slap, glass break, coin, and bonus cues from the Hugging Face dataset.
- [x] Bundle audio assets into the Android APK during CI, not via runtime streaming.
- [x] Verify downloaded files against dataset SHA-256 hashes.
- [x] Preserve EFFECTS ON/OFF and existing music/custom music controls.
- [x] Keep synthesized fallback for unmapped effects.
- [ ] Verify successful CI build and APK artifact.
- [ ] Test all sound cues with airplane mode enabled on a physical Android device.
- [ ] Verify effects toggle and background/custom music behavior on device.

## Planned milestones
### 1.5 — World variety
- Add city, park, and shopping-center themes.
- Introduce distinct obstacle sets and background parallax.
- Add difficulty ramp with fair reaction windows.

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
- Accessibility, localization, performance, and battery review.
- Play policy and data-safety audit based on actual implementation.

## Definition of done for each iteration
1. Code changes committed with a clear message.
2. Build/test result recorded; never claim a build passed unless CI confirms it.
3. Device QA results documented separately from CI.
4. Changelog and development status updated.
5. Next iteration risks and priorities documented.
