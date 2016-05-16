package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown2F implements SCNInstruction {
    private static final byte FIRST = 0x2F;
    
    private byte empty;
    
    public SCNInstructionUnknown2F(SCNFile file) throws IOException {
        empty = file.readByte();
    }
}
