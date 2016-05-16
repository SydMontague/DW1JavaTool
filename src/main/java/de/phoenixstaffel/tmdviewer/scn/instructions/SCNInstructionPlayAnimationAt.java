package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionPlayAnimationAt implements SCNInstruction {
    private static final byte FIRST = 0x53;
    
    private byte entity;
    private byte animation;
    private byte target;
    
    public SCNInstructionPlayAnimationAt(SCNFile file) throws IOException {
        entity = file.readByte();
        animation = file.readByte();
        target = file.readByte();
    }
}
