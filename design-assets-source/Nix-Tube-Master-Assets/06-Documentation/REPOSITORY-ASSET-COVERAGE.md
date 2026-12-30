# Repository Asset Coverage — Nix-Tube Rebrand

Baseline cross-check: current `UZO-LIFE/Nix-Tube` repository tree and the supplied Stage 2A audit.

The repository tree currently exposes 367 matching image/vector/XML resources under app resources, Assets, Fastlane and docs-related paths. This count includes Android XML resources and non-brand functional UI assets; it is not a count of unique brand artworks.

## Included in this package
- Master symbol and wordmark source artwork.
- 31 icon-family SVG and PNG concept exports, retaining the 31 existing alias identities and order.
- Adaptive foreground/background and monochrome source artwork.
- Derivative logo masters for splash, notification, About/onboarding, widgets, player fallback and share-card contexts.
- README banner, feature graphics and badge template.
- Nightly branding guidance.
- Integration and asset mapping documentation.

## Excluded by design
- Existing application screenshots in `Assets/*.jpeg`.
- Fastlane `phoneScreenshots/*.jpg`.
- Any newly fabricated app screenshots. Capture these from a real Nix-Tube APK after integration.

## Still requires repository-specific integration
The package supplies source artwork and visual guidance; it does not blindly overwrite every Android XML drawable. Existing functional icons, third-party brand marks, layout resources, splash theme variants and source-code-embedded vector paths must be individually mapped and updated in the Android project.

Known integration touchpoints from Stage 2A:
- `FlowHeaderLogoIcon.kt` inline SVG path constants.
- `AboutScreen.kt` brand mark and old external links.
- `PlayerArtwork.kt` and `PlayerAppearancePreviews.kt` fallback assets.
- `StoryShareCard.kt` share-card attribution.
- `NotificationHelper.kt` small notification icon.
- `app/src/main/res/drawable/` logo, launcher, splash and notification assets.
- `app/src/nightly/res/` launcher/splash overlays.
- `app/src/main/res/values*/strings.xml` app labels and visible brand text.
- `README.md` remote Flow-hosted graphics and badges.
- Fastlane icon and text metadata (screenshots excluded).

## Preserve
- All 31 activity-alias names and order.
- AppIcons registry and manifest/registry/nightly parity.
- Existing app functionality and third-party brand marks.
- GPLv3, upstream copyright headers and third-party notices.
- Technical compatibility identifiers identified in Stage 2A.
