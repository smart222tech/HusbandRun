# Husband, Run! — Roadmap

## Product direction
A colorful anime/chibi comedy endless-runner for Android. The player controls the husband, dodges everyday obstacles, collects gifts and bonuses, and progresses through family-themed locations.

## Release principles
- Do not advertise features that are not implemented in the shipped build.
- Keep gameplay readable on small screens; prioritize clear silhouettes, slower readable obstacle cues, and accessible touch controls.
- Preserve offline play for the core run loop where technically possible.
- Save progress locally and handle app restarts safely.
- Keep privacy disclosures aligned with the actual SDKs, permissions, analytics, ads, and network behavior.

## Planned milestones
### 1.4 — Core feel and readability
- Tune obstacle speed and spawn spacing.
- Improve character run, jump, hit, and recovery animations.
- Increase obstacle/icon size and visual clarity.
- Add clear tutorial hints and pause/restart flow.
- Add audio and haptic settings with safe defaults.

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
3. Screenshots captured from the actual build for store use.
4. Changelog updated.
5. Next iteration risks and priorities documented.

## Current status
This roadmap is a planning document. Feature completion and build status must be verified against the current source and CI runs before being marked complete.

## Build 008 follow-up
Camera zoom 0.88 and slower acceleration implemented; validate on device. Next: obstacle readability and tutorial hints.


## Build 009 follow-up
- Startup crash fixed by correcting constant initialization order; CI regression checks added.
- Validate the release AAB on a physical Android device before any Play testing rollout.


## Build 010 follow-up
- Implemented wider camera framing, larger obstacle art, readable localized labels and action prompts, slower opening pace, and wider spawn spacing.
- Reworked runner limb animation and added a strong slap facial reaction.
- Remaining acceptance: inspect on physical device at portrait and landscape sizes; tune label placement and obstacle reaction time from real play feedback.
