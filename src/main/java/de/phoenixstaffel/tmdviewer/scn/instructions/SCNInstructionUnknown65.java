package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown65 implements SCNInstruction {
    private static final byte FIRST = 0x65;
    private byte empty; 
    
    public SCNInstructionUnknown65(SCNFile file) throws IOException {
        empty = file.readByte();
    }
}
