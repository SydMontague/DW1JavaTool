package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionLearnMove implements SCNInstruction {
    private static final byte FIRST = 0x2E;
    private byte move;
    
    public SCNInstructionLearnMove(SCNFile file) throws IOException {
        move = file.readByte();
    }
}
