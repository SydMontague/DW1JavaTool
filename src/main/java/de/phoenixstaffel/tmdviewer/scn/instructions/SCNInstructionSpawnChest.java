package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSpawnChest implements SCNInstruction {
    private static final byte FIRST = 0x75;
    
    private byte id;
    private byte unknown1; // TODO
    
    private byte x;
    private short empty;
    
    private byte unknown2; // TODO
    private byte y;
    
    private short rotation;
    private short trigger;
    
    public SCNInstructionSpawnChest(SCNFile file) throws IOException {
        id = file.readByte();
        unknown1 = file.readByte();
        x = file.readByte();
        empty = file.readShort();
        unknown2 = file.readByte();
        y = file.readByte();
        rotation = file.readShort();
        trigger = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "spawnChest " + id + " " + unknown1 + " " + x + " " + empty + " " + unknown2 + " " + y + " " + rotation
                + " " + trigger;
    }
    
}
