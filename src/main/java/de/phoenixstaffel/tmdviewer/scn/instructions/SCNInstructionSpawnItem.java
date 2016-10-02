package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSpawnItem implements SCNInstruction {
    private static final byte FIRST = 0x74;

    private byte id;
    private short x;
    private short y;
    
    public SCNInstructionSpawnItem(SCNFile file) throws IOException {
        id = file.readByte();
        x = file.readShort();
        y = file.readShort();
    }

    @Override
    public String getCode() {
        return "spawnItem " + id + " " + x + " " + y;
    }
}
