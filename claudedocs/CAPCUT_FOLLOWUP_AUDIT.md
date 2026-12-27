# CapCut 20.7.0 follow-up audit

## Scope

Audit seven independent areas against the pinned `20.7.0` (`20701600`) APK and current `abb63a7` patch source. Implement only concrete client-side gates with verified descriptors, semantics, and safe return values. Keep server-side credits, cloud entitlements, and account-bound allowances out of the unlock claims.

| Area | Observable acceptance |
|---|---|
| Premium asset libraries | Premium effects, filters, transitions, animations, stickers, fonts, and text templates remain visible and pass verified local purchase/usage gates without hiding free or already accessible assets. |
| Advanced export controls | Additional local locks on 4K, 60 FPS, HDR, bitrate, codec, and custom export settings are removed only where a distinct verified gate exists. |
| Remaining subscription checks | New hooks cover real feature checks missed by `Unlock Ultra Plan`; duplicates and inverted gates are excluded. |
| Commercial assets and sharing | Local commercial-use and project-sharing UI gates are unlocked where practical; server refusal remains a documented runtime boundary. |
| Remaining upsells | Subscription banners, upgrade prompts, export paywalls, and premium upsells use narrow gates without suppressing errors or functional dialogs. |
| Restrictive patch options | Login blocking, region spoofing, telemetry blocking, and ad removal can be deselected independently; required dependency edges are corrected. |
| Package-size options | Locale slimming stays optional; a separate optional ARM64-only resource patch removes only other native ABI directories. |

## Approach

Run read-only audits in parallel using `C:/Users/durge/capcut_scratch/work/smali_out` as the 20.7.0 reference. Inspect complete method bodies and callers before proposing a hook. Reuse existing patch files for shared entitlements and upsells; create separate patch files only for independently selectable behavior. Validate fingerprint matches against the real APK, then build the bundle, apply all selected default patches, inspect output DEX instructions, sign, and verify the resulting APK.

Runtime behavior on an Android device remains a separate acceptance gate for server-backed asset downloads and export completion.
