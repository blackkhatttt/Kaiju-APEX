# KAIJU APEX

A Minecraft Java mod built for **Minecraft 1.21.1 + NeoForge**.

## Current development target

- **Version:** 0.1.0
- **Loader:** NeoForge 21.1.235
- **Java:** 21
- **Animation library:** GeckoLib 4.9.2
- **Model workflow:** Blockbench + Java

## First prototype: Theotokage

The initial prototype registers Theotokage as a large creature with custom base attributes and basic wandering/look goals. Its current renderer is a temporary vanilla placeholder; the original Blockbench model, textures, and GeckoLib animations will replace it in a later development step.

For an initial in-game test, use:

```mcfunction
/summon kaijuapex:theotokage
```

## Build

The GitHub Actions workflow builds the mod automatically on pushes to `main` and on pull requests. Open **Actions → Build KAIJU APEX** and download the generated artifact.

The build requires Java 21 and Gradle 8.10.2.

## Project structure

- `entity/` — kaiju entity logic
- `registry/` — entity and attribute registration
- `client/` — client-only renderers
- `assets/kaijuapex/` — models, textures, animations, and translations

## Fan-project notice

KAIJU APEX is an independent fan project and is not affiliated with or endorsed by Mojang Studios, Microsoft, or Toho Co., Ltd. A disclaimer or credit does not grant permission to use third-party intellectual property. Any third-party characters, designs, sounds, or fan concepts will need their applicable permissions and attribution checked before redistribution. Original KAIJU APEX characters and assets will be identified separately.

## Credits

- NeoForge — mod loader and development tools.
- GeckoLib — entity animation library.
- Blockbench — model and animation authoring.
