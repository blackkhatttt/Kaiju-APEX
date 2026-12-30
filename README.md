# KAIJU APEX

A Minecraft Java mod built for **Minecraft 1.21.1 + NeoForge**.

## Current development target

- **Version:** 0.2.0
- **Loader:** NeoForge 21.1.235
- **Java:** 21
- **Animation library:** GeckoLib 4
- **Model workflow:** Blockbench-compatible GeckoLib geometry and animation JSON

## Theotokage prototype

Theotokage is the first original kaiju prototype.

Current features:
- 500 health, 20 base attack damage and strong knockback resistance.
- Targets nearby players and retaliates when hurt.
- Wanders, looks around and follows targets.
- GeckoLib model resource with a broad torso, head, arms, legs, segmented tail and dorsal plates.
- Idle and walking animation controllers.

The current texture is still a temporary vanilla placeholder. A dedicated 64x64 Theotokage texture and refined Blockbench model/UV pass are still pending.

Test in-game with:

```mcfunction
/summon kaijuapex:theotokage
```

## Build

GitHub Actions builds the mod automatically on pushes to `main` and pull requests. Open **Actions → Build KAIJU APEX** and download the generated artifact.

Build requirements: Java 21 and Gradle 8.14.

## Project structure

- `entity/` — kaiju entity logic and AI
- `registry/` — entity and attribute registration
- `client/` — GeckoLib model and renderer
- `assets/kaijuapex/geo/` — creature geometry
- `assets/kaijuapex/animations/` — animation definitions
- `assets/kaijuapex/textures/` — creature textures (custom texture pending)

## Fan-project notice

KAIJU APEX is an independent fan project and is not affiliated with or endorsed by Mojang Studios, Microsoft, or Toho Co., Ltd. A disclaimer or credit does not grant permission to use third-party intellectual property. Any third-party characters, designs, sounds, or fan concepts will need their applicable permissions and attribution checked before redistribution. Original KAIJU APEX characters and assets will be identified separately.

## Credits

- NeoForge — mod loader and development tools.
- GeckoLib — entity animation library.
- Blockbench — model and animation authoring.
