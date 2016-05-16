package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * sets a trigger bit to 0
 * first affected byte is 0xC1196D
 */
public class SCNInstructionUnsetTrigger implements SCNInstruction {
    private static final byte FIRST = (byte) 0x1D;
    private byte empty;
    private short bit;
    private byte notEmpty2;
    
    public SCNInstructionUnsetTrigger(SCNFile file) throws IOException {
        empty = file.readByte();
        bit = file.readShort();
    }
}
