package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown76 implements SCNInstruction {
    private static final byte FIRST = 0x76;
    
    private byte value1;
    
    public SCNInstructionUnknown76(SCNFile file) throws IOException {
        value1 = file.readByte();
    }
}
