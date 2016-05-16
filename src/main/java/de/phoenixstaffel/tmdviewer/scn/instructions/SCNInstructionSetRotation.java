package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionSetRotation implements SCNInstruction {
    private static final byte FIRST = 0x4D;
    
    private byte entity;
    private short rotation;
    
    public SCNInstructionSetRotation(SCNFile file) throws IOException {
        entity = file.readByte();
        rotation = file.readShort();
    }
}
