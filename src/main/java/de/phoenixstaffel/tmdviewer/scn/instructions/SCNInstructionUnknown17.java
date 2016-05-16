package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown17 implements SCNInstruction {
    private static final byte FIRST = 0x17;
    
    private byte empty;
    private short value1;
    private short value2;
    
    public SCNInstructionUnknown17(SCNFile file) throws IOException {
        empty = file.readByte();
        value1 = file.readShort();
        value2 = file.readShort();
    }
}
