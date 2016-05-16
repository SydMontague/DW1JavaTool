package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown3F implements SCNInstruction {
    private static final byte FIRST = 0x3F;
    
    private byte empty;
    private short value;
    
    public SCNInstructionUnknown3F(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readShort();
    }
}
