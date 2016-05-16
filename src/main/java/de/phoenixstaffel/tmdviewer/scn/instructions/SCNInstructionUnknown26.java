package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown26 implements SCNInstruction {
    private static final byte FIRST = 0x26;
    
    private byte empty;
    private short value;
    
    public SCNInstructionUnknown26(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readShort();
    }
}
