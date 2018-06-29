package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionEntityWalkToWithCamera implements SCNInstruction {
    private static final byte FIRST = 0x52;

    private byte entity;
    private short positionX;
    private short positionY;
    private short sprint; // 0 = walk, 1 = sprint

    public SCNInstructionEntityWalkToWithCamera(SCNFile file) throws IOException {
        entity = file.readByte();
        positionX = file.readShort();
        positionY = file.readShort();
        sprint = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "entityWalkToWithCamera " + Byte.toUnsignedInt(entity) + " " + positionX + " " + positionY + " "
                + (sprint == 0 ? "false" : "true");
    }
}
