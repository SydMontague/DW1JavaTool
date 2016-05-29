package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionEntityWalkToEntity implements SCNInstruction {
    private static final byte FIRST = 0x51;
    
    private byte entity;
    private byte sprint; //0 = walk, 1 = sprint, higher irregular
    private byte target;
    
    public SCNInstructionEntityWalkToEntity(SCNFile file) throws IOException {
        entity = file.readByte();
        sprint = file.readByte();
        target = file.readByte();
    }
}
