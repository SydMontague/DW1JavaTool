package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetRotation implements SCNInstruction {
    private static final byte FIRST = 0x4D;

    private byte entity;
    private short rotation;

    public SCNInstructionSetRotation(SCNFile file) throws IOException {
        entity = file.readByte();
        rotation = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "entitySetRotation " + Byte.toUnsignedInt(entity) + " " + rotation;
    }
}
