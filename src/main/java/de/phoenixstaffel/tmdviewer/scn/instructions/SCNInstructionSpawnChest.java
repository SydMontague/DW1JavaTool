package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSpawnChest implements SCNInstruction {
    private static final byte FIRST = 0x75;
    
    private byte id;
    
    private short x;
    private short empty;
    private short y;
    
    private short rotation;
    private short trigger;
    
    public SCNInstructionSpawnChest(SCNFile file) throws IOException {
        id = file.readByte();
        x = file.readShort();
        empty = file.readShort();
        y = file.readShort();
        rotation = file.readShort();
        trigger = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "spawnChest " + id + " " + x + " " + empty + " " + y + " " + rotation + " " + trigger;
    }
    
}
