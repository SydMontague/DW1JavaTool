package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown7C implements SCNInstruction {
    private static final byte FIRST = 0x7C;
    
    private byte value1;
    private short value2;
    private short value3;
    private short value4;
    
    public SCNInstructionUnknown7C(SCNFile file) throws IOException {
        value1 = file.readByte();
        value2 = file.readShort();
        value3 = file.readShort();
        value4 = file.readShort();
    }
}
