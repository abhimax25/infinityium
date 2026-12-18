# Infinityium

### The Ultimate Cosmic Armor Experience for Minecraft

Infinityium is an overpowered armor and progression mod for **Minecraft Java Edition 1.20.1**, built for Minecraft Forge.

Discover powerful armor abilities, craft rare materials through an advanced Cosmic Forge, and unlock the full potential of the Infinityium set.

---

## ✨ Features

- **Powerful Armor:** Each armor piece provides unique abilities.
- **Full-Set Bonuses:** Enhanced protection, absorption, combat attributes, and a cosmic aura.
- **Automatic Repair:** Infinityium armor repairs itself while worn.
- **Cosmic Forge:** A custom 36-input-slot crafting system for advanced progression.
- **Operator Commands:** Convenient commands for testing and administration.
- **Configurable Gameplay:** Customize selected abilities and effects.

## 🛡️ Armor Abilities

| Armor Piece | Abilities |
|---|---|
| Helmet | Night Vision and Water Breathing |
| Chestplate | Regeneration, damage reduction, and Fire Resistance |
| Leggings | Strength and movement bonuses |
| Boots | Tracked survival flight and fall protection |
| Full Set | Enhanced protection, Absorption, combat attributes, and cosmic aura |

Infinityium armor is fire-resistant and automatically repairs while worn.

## 📋 Requirements

- Minecraft Java Edition **1.20.1**
- Minecraft Forge for **1.20.1**
- Java 17

Optional integrations reference items from Create, Mekanism, Botania, Applied Energistics 2, and Ars Nouveau. These mods are not hard dependencies.

## 📥 Installation

1. Install Minecraft Forge for Minecraft 1.20.1.
2. Download the latest `infinityium` JAR from the **Releases** section.
3. Open your Minecraft game directory.
4. Open or create the `mods` folder.
5. Place the downloaded JAR inside `mods`.
6. Launch Minecraft using your Forge 1.20.1 profile.

## 🌌 Cosmic Forge and Progression

The **Infinityium Cosmic Forge** provides 36 input slots and supports large ingredient quantities across multiple stacks. Its inventory persists between uses.

Infinityium progression recipes are processed through the Cosmic Forge rather than the standard 3×3 crafting table.

Recipes require their complete ingredients and quantities. Optional-mod ingredients are not replaced with vanilla alternatives.

### Optional Integrations

| Mod | Referenced Items |
|---|---|
| Create | Precision Mechanism, Mechanical Crafter |
| Mekanism | Atomic Alloy, Pellet Polonium, Refined Obsidian Ingot |
| Botania | Terrasteel Ingot, Gaia Ingot |
| Applied Energistics 2 | Singularity |
| Ars Nouveau | Source Gem |

These integrations use registry IDs and are not hard dependencies. A recipe requiring an absent item cannot be crafted until the relevant mod is installed. Compatibility with individual mod releases should be verified.

## ⚙️ Commands

All commands use the `/infinityium` root.

| Command | Description |
|---|---|
| `/infinityium help` | Display available commands |
| `/infinityium give armour [player]` | Give the armor set |
| `/infinityium give materials [player]` | Give Infinityium materials |
| `/infinityium give forge [player]` | Give the Cosmic Forge |
| `/infinityium effects` | Display armor effects |
| `/infinityium repair` | Repair the held item |
| `/infinityium enchant <enchantment-id> <level>` | Enchant the held item (levels 1–255) |

These are operator commands and require appropriate permissions.

## 🔧 Configuration

The common configuration file is:

`config/infinityium-common.toml`

Available settings include:

- Full-set bonuses
- Armor flight
- Optional integrations
- Damage reduction
- Movement bonuses
- Cosmic aura particles
- Particle intervals

## ⚠️ Current Limitations

- Lava walking is not implemented.
- The Cosmic Forge does not currently include recipe-book integration.
- Each recipe produces one output item per craft.
- Optional integration registry IDs have not been verified against every upstream mod release.
- Extended Crafting integration is not currently included.

Some armor and attribute values are intentionally extremely powerful and may interact unexpectedly with other gameplay mods.

## 🧱 Building from Source

Requirements: Java 17 and the included Gradle wrapper.

Run:

```bash
./gradlew build
```

The built mod JAR is generated in:

`build/libs/`

## 🔒 Security and Transparency

Infinityium is distributed as a Minecraft mod JAR, not as a separate installer.

For transparency, releases should include the corresponding source code and a SHA-256 checksum of the published JAR.

Always download releases from this project's official GitHub Releases page.

## 📄 License

See the repository for licensing information.
