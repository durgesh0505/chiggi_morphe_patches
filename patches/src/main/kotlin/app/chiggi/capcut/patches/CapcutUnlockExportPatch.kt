package app.chiggi.capcut.patches

import app.chiggi.capcut.patches.shared.Constants
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.AccessFlags

private const val ULTRA_HD_FUNCTION = "LX/BpT;"
private const val ULTRA_HD_CONFIG = "Lcom/vega/subscriptionapi/settings/LvOneClickExportUltraHdConfigs;"

private fun ultraHdGate(definingClass: String, name: String) = Fingerprint(
    definingClass = definingClass,
    name = name,
    returnType = "Z",
    parameters = listOf(),
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
)

private val ultraHdGates = listOf(
    ultraHdGate(ULTRA_HD_FUNCTION, "Z3"),
    ultraHdGate(ULTRA_HD_FUNCTION, "Z0"),
    ultraHdGate(ULTRA_HD_FUNCTION, "m0"),
    ultraHdGate(ULTRA_HD_FUNCTION, "x3"),
    ultraHdGate(ULTRA_HD_CONFIG, "d"),
    ultraHdGate(ULTRA_HD_CONFIG, "f"),
    ultraHdGate(ULTRA_HD_CONFIG, "i"),
)

@Suppress("unused")
val capcutUnlockExportPatch = bytecodePatch(
    name = "Unlock Ultra HD Export",
    description = "Unlocks CapCut Ultra HD export entitlements and enables the high-resolution export controls.",
    default = true,
) {
    compatibleWith(Constants.COMPATIBILITY_CAPCUT)

    execute {
        ultraHdGates.forEach {
            it.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
        }

        println("[Unlock Ultra HD Export] Applied ${ultraHdGates.size} hooks -> Ultra HD export gates and controls enabled.")
    }
}
