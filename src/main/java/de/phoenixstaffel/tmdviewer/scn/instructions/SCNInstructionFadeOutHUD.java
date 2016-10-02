package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Fades out the HUD, will blend in the next tick.
 * Best used when linked to a delay.
 */
@SuppressWarnings("unused")
public class SCNInstructionFadeOutHUD implements SCNInstruction {
    private static final byte FIRST = 0x27;
    private byte empty;

    public SCNInstructionFadeOutHUD(SCNFile file) throws IOException {
        empty = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "fadeoutHud";
    }
}
