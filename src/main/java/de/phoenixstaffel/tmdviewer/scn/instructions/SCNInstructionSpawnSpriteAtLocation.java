package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSpawnSpriteAtLocation implements SCNInstruction {
    private static final byte FIRST = 0x7D;
    
    private byte sprite;
    private short x;
    private short y;
    private short z;
    private short unk;
    
    public SCNInstructionSpawnSpriteAtLocation(SCNFile file) throws IOException {
        sprite = file.readByte();
        x = file.readShort();
        y = file.readShort();
        z = file.readShort();
        unk = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "setRectImpassible " + sprite + " " + x + " " + y + " " + z + " " + unk;
    }
}
