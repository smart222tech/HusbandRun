# Audio assets and licenses

## Background music — Build 014
Source dataset: [Purple Maple Anime Game BGM](https://huggingface.co/datasets/AI-Purple-maple/purplemaple-anime-game-bgm)

The following five tracks are individually marked `CC0-1.0` in the dataset metadata and are bundled locally in the Android build:

| File | Track | Use |
|---|---|---|
| `pm-23-musicbox-horizon-loop.ogg` | Musicbox Horizon | Menu theme |
| `pm-25-pixel-hero-dash-loop.ogg` | Pixel Hero Dash | Gameplay |
| `pm-26-dungeon-bit-crawler-loop.ogg` | Dungeon Bit Crawler | Gameplay |
| `pm-55-sky-island-8bit-loop.ogg` | Sky Island 8bit | Gameplay |
| `pm-56-cyber-castle-16bit-loop.ogg` | Cyber Castle 16bit | Gameplay |

Dataset author/creator information: Purple Maple (AI王紫楓), https://bgm.ai-purplemaple.com.
CC0 does not require attribution; this credit is provided as a courtesy. Do not assume the dataset's CC-BY tracks are CC0.

## Sound effects
Source dataset: [SFXMint CC0 Sound Effects](https://huggingface.co/datasets/flreey/sfxmint-cc0-sound-effects), declared CC0-1.0.

The selected local MP3 files for jump, landing, collision, slap, glass break, coin, power-up, Soft Giggle, whistle and trumpet fanfare are downloaded and validated during the Android CI build.

The successful-dodge Soft Giggle is sourced from [SFXMint](https://sfxmint.com/sounds/soft-giggle) and is marked CC0-1.0 in the Hugging Face dataset metadata. It is now bundled locally as `soft-giggle.mp3` and works offline. The whistle and fanfare are also selected from the same CC0 sample set.
