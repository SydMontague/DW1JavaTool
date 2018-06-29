package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionEntityWalkToEntityWithCamera implements SCNInstruction {
    private static final byte FIRST = 0x53;

    private byte entity;
    private byte sprint; // 0 walk, 1 sprint, higher irregular
    private byte target;

    public SCNInstructionEntityWalkToEntityWithCamera(SCNFile file) throws IOException {
        entity = file.readByte();
        sprint = file.readByte();
        target = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "entityWalkToEntityWIthCamera " + Byte.toUnsignedInt(entity) + " " + (sprint == 0 ? "false" : "true") + " " + Byte.toUnsignedInt(target);
    }
}
