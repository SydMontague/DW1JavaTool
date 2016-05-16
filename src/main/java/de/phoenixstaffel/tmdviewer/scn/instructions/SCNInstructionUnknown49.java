package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

//TODO "move to toilet"?
public class SCNInstructionUnknown49 implements SCNInstruction {
    private static final byte FIRST = 0x49;
    private byte target;
    
    public SCNInstructionUnknown49(SCNFile file) throws IOException {
        target = file.readByte();
    }
}
