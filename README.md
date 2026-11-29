# PvP Client

A modular Minecraft Java Edition Fabric client focused on PvP quality-of-life features, HUD customization, and a lightweight in-game interface.

## Features

- Modular HUD editor
- ClickGUI module menu
- Draggable HUD elements
- Module categories and toggles
- Compact mobile-friendly interface
- Configuration saving
- Fabric-based client-side mod

More PvP, QoL, visual, and automation features are planned.

## Requirements

- Minecraft Java Edition 1.21.11
- Fabric Loader
- Fabric API for 1.21.11
- Java 21

## Installation

1. Install Fabric Loader for Minecraft 1.21.11.
2. Install Fabric API for 1.21.11.
3. Place `pvpclient-1.0.0.jar` in your `.minecraft/mods` folder.
4. Launch the Fabric profile.

## Controls

| Action | Default key |
|---|---|
| Open ClickGUI | Insert |
| Open HUD Editor | Right Shift |

You can rebind both actions in:

Options -> Controls -> Key Binds -> Miscellaneous

## Building

Run:

    ./gradlew clean build

The compiled mod is located in:

    build/libs/

Use `pvpclient-1.0.0.jar`, not the `-sources.jar` file.

## Contributing

Contributions are welcome. Please keep changes client-side, performance-friendly, and consistent with the project’s non-commercial license.

See CONTRIBUTING.md for details.

## License

This project uses the custom PvP Client Non-Commercial License.

You may use, modify, and share the project for free, but you may not sell it, paywall features, charge for access, or monetize it. You must provide visible credit to the original author.

See LICENSE for the full terms.
