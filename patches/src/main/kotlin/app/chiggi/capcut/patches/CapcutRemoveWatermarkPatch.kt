package app.chiggi.capcut.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import app.chiggi.capcut.patches.shared.Constants
import com.android.tools.smali.dexlib2.AccessFlags

private object WatermarkBusinessFunctionM0Fingerprint : Fingerprint(
    definingClass = "Lcom/vega/subscription/biz/function/WatermarkBusinessFunction;",
    name = "M0",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf("Lcom/vega/subscriptionapi/biz/function/WatermarkSceneParams;"),
)

private object WatermarkBusinessFunctionH4Fingerprint : Fingerprint(
    definingClass = "Lcom/vega/subscription/biz/function/WatermarkBusinessFunction;",
    name = "H4",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf("Lcom/lemon/lv/clipmonetize/wrapper/BenefitResource;"),
)

private object WatermarkBusinessFunctionJ4Fingerprint : Fingerprint(
    definingClass = "Lcom/vega/subscription/biz/function/WatermarkBusinessFunction;",
    name = "J4",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf("LX/3pk;", "Lcom/lemon/lv/clipmonetize/wrapper/BenefitResource;"),
)

private object WatermarkBusinessFunctionA4Fingerprint : Fingerprint(
    definingClass = "Lcom/vega/subscription/biz/function/WatermarkBusinessFunction;",
    name = "A4",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf("Lcom/lemon/lv/clipmonetize/wrapper/BenefitResource;"),
)

private object WatermarkBusinessFunctionD2Fingerprint : Fingerprint(
    definingClass = "Lcom/vega/subscription/biz/function/WatermarkBusinessFunction;",
    name = "D2",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
)

private object EditConfigKFingerprint : Fingerprint(
    definingClass = "Lcom/lemon/lv/editor/EditConfig;",
    name = "k",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
)

@Suppress("unused")
val capcutRemoveWatermarkPatch = bytecodePatch(
    name = "Remove Watermark",
    description = "Forces CapCut watermark-removal gates and default ending gate to allow export without watermark or outro.",
    default = true,
) {
    compatibleWith(Constants.COMPATIBILITY_CAPCUT)

    execute {
        var patched = 0

        fun forceTrue(fp: Fingerprint) {
            fp.method.addInstructions(
                0,
                """
                    const/4 v0, 0x1
                    return v0
                """,
            )
            patched++
        }

        fun forceFalse(fp: Fingerprint) {
            fp.method.addInstructions(
                0,
                """
                    const/4 v0, 0x0
                    return v0
                """,
            )
            patched++
        }

        forceTrue(WatermarkBusinessFunctionM0Fingerprint)
        forceTrue(WatermarkBusinessFunctionH4Fingerprint)
        forceTrue(WatermarkBusinessFunctionJ4Fingerprint)
        forceTrue(WatermarkBusinessFunctionA4Fingerprint)
        forceFalse(WatermarkBusinessFunctionD2Fingerprint)
        forceFalse(EditConfigKFingerprint)

        println("[Remove Watermark] Applied $patched hooks -> watermark and default ending gates forced to allow removal.")
    }
}
