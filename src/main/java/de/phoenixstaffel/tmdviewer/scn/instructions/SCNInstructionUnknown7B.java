package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown7B implements SCNInstruction {
    private static final byte FIRST = 0x7B;
    
    private byte value1;
    private short value2;
    
    public SCNInstructionUnknown7B(SCNFile file) throws IOException {
        value1 = file.readByte();
        value2 = file.readShort();
    }
}
