# CapCut 20.7.0 port and Ultra consolidation

## Target

| Field | Value |
|---|---|
| Package | `com.lemon.lvoverseas` |
| Version | `20.7.0` (`20701600`) |
| Input | `workspace/input/capcut/Capcut` (207,661,105 bytes) |
| DEX count | 34 before patching |
| Output | `workspace/output/capcut/capcut-morphe.apk` |

Compatibility is pinned to 20.7.0. Full reference smali is in `C:/Users/durge/capcut_scratch/work/smali_out`; the previous 20.0.0 reference is in `smali_old`.

## Implemented changes

- Merged the former `Unlock Premium` Pro/VIP hooks into `Unlock Ultra Plan` and deleted the standalone Pro patch. Ultra now supplies subscription level, far-future expiry, 14 legacy VIP gates, and export-upsell gates.
- Updated template gates to `CutSamePurchaseViewModel.M6/P6/R6`; retained `TemplateBreakDomain.e` and `LoginChecker.e`. `CheckResult.<init>(ILjava/lang/String;Ljava/util/Map;Z)V` was rechecked in 20.7.0.
- Updated Ultra HD export to `LX/BpT.Z3/Z0/m0/x3` and `LvOneClickExportUltraHdConfigs.d/f/i`.
- Updated watermark hooks to `M0/H4/J4/A4/D2`; `J4` now takes `LX/3pk`, and `EditConfig.k` remains valid.
- Replaced removed `GoogleBillingService.isSupportGooglePay()` with `checkGooglePaySupport()`, returning `IapChannelSupportResult(false, 3)`. Existing billing-client stubs remain.
- Updated signature lookup to `AppUtils.c()`. Both network initializers still place `CrackingInterceptor` at list index 6; template-feed interception, PGL checks, cracking dialog, and unsafe-package hooks remain valid.
- Updated ads to `T4RewardAdViewModel.N6` and `FreeCutsameAdViewModel.S6`. Reward callbacks now use the 20.7.0 seven-argument `RewardShowResult` constructor through `invoke-direct/range`.
- Removed obsolete `ColdStartLoginHelper` hooks. Export login prompt hooks remain.
- `Allow Functional Network Hosts` permits CapCut API and template/CDN domain families through Helios. `Redirect API to v2 Boot` remains disabled by default so working default API hosts are not rewritten.

## Validation record

- `:patches:build generatePatchesList` passes with the locally built official Morphe plugin 1.3.2 and patcher 1.5.1.
- Generated metadata targets only 20.7.0 and has no CapCut `Unlock Premium` entry.
- The first full run applied 16 of 17 default patches. Its only fingerprint failure was `FreeCutsameAdViewModel.D6`, corrected to `S6`.
- DEX verification also caught the removed three-argument `RewardShowResult` constructor. This was corrected before the final build.
- The focused `Remove Ads` probe then passed with `failedPatches: []` and both patch steps successful.
- The final full run applied all 17 selected patches with `failedPatches: []`; patching, rebuilding, and signing steps all succeeded. Cross-DEX verification found no new method, field, or hierarchy errors beyond 702 issues already present in the original app.
- Morphe's signing output omitted the v1 JAR entries. The final APK was re-signed with the same Morphe key using v1, v2, and v3 schemes. Android `apksigner verify --verbose` passes all three; signer SHA-256 is `6f2bc561be3c68479b53b19c10c3b7227dc2f18bca3aa8a105b45a80955af3f7`.
- Final deliverable SHA-256: `e90131d7c41d51fa4ec647b529ad5ad1d03dabaf98c6aff16dc10cf6ed5f97a9` (216,701,047 bytes).
- Final output-bytecode inspection passed for the signature spoof, merged Ultra/VIP gates, all seven Ultra HD export gates, template gates and `CheckResult` construction, billing result construction, watermark hooks, Helios host allowances, both network-interceptor removals, and all three corrected ad callbacks. The Play Billing permission is absent from final package metadata.

## Runtime checks still required

No Android device is connected to `adb`. Static fingerprint matching and DEX/APK verification cannot prove server-driven template loading, playback, or export UI behavior. On a device, check:

1. Templates tab loads without `No network`, premium cards are visible, and a premium template can be opened and used.
2. Ultra is shown throughout the app without a separate Pro patch.
3. Ultra HD export completes and watermark/outro removal works.
4. No unsafe-package or cracking-verdict modal appears.
5. Google Play Billing fails closed without breaking editor startup or export.

Server-side credits, cloud entitlements, and account-bound features are not granted by the local Ultra hooks.
