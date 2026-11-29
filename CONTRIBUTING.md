# Contributing to PvP Client

Thanks for considering a contribution.

## Rules

- Keep contributions client-side.
- Do not add paid, premium, subscription, key-based, or monetized features.
- Do not add features intended to give an unfair advantage in multiplayer.
- Keep the UI lightweight and mobile-friendly.
- Avoid unnecessary background blur, heavy shaders, or excessive particle effects.
- Test your changes before opening a pull request.

## Getting started

Clone the repository:

    git clone https://github.com/adamjogkins-eng/PvPClient.git
    cd PvPClient
    ./gradlew clean build

## Code style

- Use clear class and method names.
- Keep modules modular and configurable.
- Save user settings through the existing configuration system.
- Prefer simple rendering over expensive visual effects.
- Add new modules to the appropriate category.

## Pull requests

Before opening a pull request:

1. Build the project with `./gradlew clean build`.
2. Test the mod in a singleplayer world.
3. Describe what your change does.
4. Include screenshots or a short clip if the change affects the UI.
5. Confirm that your contribution follows the project license.

## Reporting issues

Include:

- Minecraft version
- Fabric Loader version
- Fabric API version
- PvP Client version
- Steps to reproduce the issue
- Relevant lines from `logs/latest.log`
