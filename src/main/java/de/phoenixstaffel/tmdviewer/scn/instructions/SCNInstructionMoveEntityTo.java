package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionMoveEntityTo implements SCNInstruction {
    private static final byte FIRST = 0x6C;

    private byte entity;
    private short positionX; // coordinates = value / 2
    private short positionY; // coordinates = value / 2
    private short animationDuration; // lower values = more speed, kinda buggy

    public SCNInstructionMoveEntityTo(SCNFile file) throws IOException {
        entity = file.readByte();
        positionX = file.readShort();
        positionY = file.readShort();
        animationDuration = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "entityMoveTo " + Byte.toUnsignedInt(entity) + " " + positionX + " " + positionY + " " + animationDuration;
    }
}
