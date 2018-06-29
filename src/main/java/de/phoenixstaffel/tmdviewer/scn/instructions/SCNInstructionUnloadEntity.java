package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnloadEntity implements SCNInstruction {
    private static final byte FIRST = 0x48;

    private byte entityId;

    public SCNInstructionUnloadEntity(SCNFile file) throws IOException {
        entityId = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "unloadEntity " + Byte.toUnsignedInt(entityId);
    }
}
