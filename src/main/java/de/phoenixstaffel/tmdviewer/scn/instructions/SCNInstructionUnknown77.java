package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown77 implements SCNInstruction {
private static final byte FIRST = 0x77;
    
    private byte value1;
    private short value2;
    private short value3;
    
    public SCNInstructionUnknown77(SCNFile file) throws IOException {
        value1 = file.readByte();
        value2 = file.readShort();
        value3 = file.readShort();
    }
}
