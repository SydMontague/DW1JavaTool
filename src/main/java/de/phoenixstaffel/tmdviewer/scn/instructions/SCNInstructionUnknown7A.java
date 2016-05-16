package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown7A implements SCNInstruction {
    private static final byte FIRST = 0x7A;
    
    private byte empty;
    private short value;
    
    public SCNInstructionUnknown7A(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readShort();
    }
}
