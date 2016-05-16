package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionSpawnSpriteAtEntity implements SCNInstruction {
    private static final byte FIRST = 0x7E;
    
    private byte entity;
    
    private short sprite;
    
    public SCNInstructionSpawnSpriteAtEntity(SCNFile file) throws IOException {
        entity = file.readByte();
        sprite = file.readShort();
    }
}
