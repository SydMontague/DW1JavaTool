package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionEntityWalkToEntityWithCamera implements SCNInstruction {
    private static final byte FIRST = 0x53;
    
    private byte entity;
    private byte animation; //0 walk, 1 sprint, higher irregular
    private byte target;
    
    public SCNInstructionEntityWalkToEntityWithCamera(SCNFile file) throws IOException {
        entity = file.readByte();
        animation = file.readByte();
        target = file.readByte();
    }
}
