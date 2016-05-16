package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown4A implements SCNInstruction {
    private static final byte FIRST = 0x4A;
    private byte target;
    
    public SCNInstructionUnknown4A(SCNFile file) throws IOException {
        target = file.readByte();
    }
}
