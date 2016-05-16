package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnloadEntity implements SCNInstruction {
    private static final byte FIRST = 0x48;
    
    private byte entityId;
    
    public SCNInstructionUnloadEntity(SCNFile file) throws IOException {
        this.entityId = file.readByte();
    }
}
