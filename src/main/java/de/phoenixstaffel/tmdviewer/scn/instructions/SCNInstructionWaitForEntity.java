package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionWaitForEntity implements SCNInstruction {
    private static final byte FIRST = 0x4A;
    private byte entityId;

    public SCNInstructionWaitForEntity(SCNFile file) throws IOException {
        entityId = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "waitForEntity " + Byte.toUnsignedInt(entityId);
    }
}
