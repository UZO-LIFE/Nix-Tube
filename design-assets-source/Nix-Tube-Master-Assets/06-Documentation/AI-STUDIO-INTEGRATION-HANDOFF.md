# AI Studio Integration Handoff

Use this package as the approved visual source direction for the Nix-Tube rebrand.

## Brand
- Product: Nix-Tube
- Installed app name: Nix
- Master symbol: continuous red ribbon N with white play triangle and near-black outline.
- No glow, grain, bevel or ornamental effects in the master mark.
- Material You adaptations are permitted for launcher variants, not for distorting the master logo.

## Scope
Integrate the entire visual identity across the Android app and repository documentation. The only excluded deliverables are actual application screenshots, which must be captured after a real APK build.

## Required order
1. Replace app-wide Flow brand marks and labels with Nix-Tube/Nix where appropriate.
2. Integrate the approved master symbol and wordmark into logo, About, onboarding, share cards and fallback artwork.
3. Integrate all 31 launcher variants, preserving alias names, order, picker functionality and parity tests.
4. Derive and validate adaptive foreground/background, monochrome, round and splash resources.
5. Update notification branding and correct the small notification icon reference.
6. Update nightly visual resources while retaining the nightly distinction.
7. Replace README-hosted Flow graphics with repository-owned Nix-Tube assets. Keep genuinely dynamic badges dynamic and use real endpoints only.
8. Update Fastlane app icon and non-screenshot graphics. Leave screenshot files untouched.
9. Verify every remaining Flow reference and classify it as historical, compatibility-required, third-party or needing replacement.

## Safety constraints
- Do not alter app logic or technical identifiers as part of visual-only work.
- Do not delete third-party logos or functional UI icons.
- Do not remove GPLv3, upstream attribution or third-party notices.
- Do not invent service endpoints, badges, download counts or translations.
- Do not claim the Android build succeeded in AI Studio; build and test in an Android-capable environment.


## Override (read first)
All logo artwork now uses the owner's uploaded image (01-Identity/Master-Symbol/Nix-Tube-Source-Original.png). It replaces the earlier redrawn geometry and its "flat, no shading" rule: keep the ribbon folds and shading.

The SVG files embed that image as raster data. They are NOT true vectors, so they cannot be imported as Android VectorDrawables. Use the PNGs for app resources, or commission a vector trace first.
