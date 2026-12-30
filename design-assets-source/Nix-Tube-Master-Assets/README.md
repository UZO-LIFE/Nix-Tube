# Nix-Tube Master Assets

This package contains the Nix-Tube master identity artwork and the complete visual rebrand asset workspace, excluding application screenshots.

## Contents
- `01-Identity/` — master symbol, wordmark and brand system.
- `02-Launcher-Icons/` — all 31 launcher icon family concepts, SVG sources, PNG exports, adaptive and monochrome masters.
- `03-Application-Branding/` — splash, notification, About/onboarding, widgets, player and share-card derivatives.
- `04-README-Assets/` — repository banner, feature graphics and badge template.
- `05-Nightly-Identity/` — nightly branding guidance.
- `06-Documentation/` — asset manifest, repository coverage and AI Studio integration instructions.
- `07-Previews/` — 31-icon contact sheet.

## Important
The logo artwork is a clean vector interpretation of the user's supplied source-of-truth image: a continuous red ribbon N with a white play symbol outlined in near-black. The master mark deliberately excludes glow, texture and decorative effects.

The 31 icons are initial family derivatives and require Android adaptive-mask/device review before integration. This package does not modify the Android repository. Application screenshots are intentionally excluded and must be captured from a real Nix-Tube APK.


## Override (read first)
All logo artwork now uses the owner's uploaded image (01-Identity/Master-Symbol/Nix-Tube-Source-Original.png). It replaces the earlier redrawn geometry and its "flat, no shading" rule: keep the ribbon folds and shading.

The SVG files embed that image as raster data. They are NOT true vectors, so they cannot be imported as Android VectorDrawables. Use the PNGs for app resources, or commission a vector trace first.
