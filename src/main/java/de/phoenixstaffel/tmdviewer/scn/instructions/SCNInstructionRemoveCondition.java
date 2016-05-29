package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Does an XOR operation on the condition byte with the given mask. <br />
 * Used to remove status like sickness or injury, but technically works on every other condition as well.
 */
public class SCNInstructionRemoveCondition implements SCNInstruction {
    private static final byte FIRST = 0x65;
    private byte mask; 
    
    public SCNInstructionRemoveCondition(SCNFile file) throws IOException {
        mask = file.readByte();
    }
}
