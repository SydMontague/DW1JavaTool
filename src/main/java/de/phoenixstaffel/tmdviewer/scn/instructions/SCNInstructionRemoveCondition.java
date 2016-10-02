package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Removes the conditions checked in the mask from the condition byte.
 * Used to remove status like sickness or injury, but technically works on every other condition as well.
 */
@SuppressWarnings("unused")
public class SCNInstructionRemoveCondition implements SCNInstruction {
    private static final byte FIRST = 0x65;

    private byte mask;
    
    public SCNInstructionRemoveCondition(SCNFile file) throws IOException {
        mask = file.readByte();
    }

    @Override
    public String getCode() {
        return "removeCondition " + mask;
    }
}
