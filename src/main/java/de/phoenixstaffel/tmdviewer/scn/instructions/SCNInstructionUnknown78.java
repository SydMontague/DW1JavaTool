package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown78 implements SCNInstruction {
private static final byte FIRST = 0x78;
    
    private byte empty;
    
    public SCNInstructionUnknown78(SCNFile file) throws IOException {
        empty = file.readByte();
    }
}
