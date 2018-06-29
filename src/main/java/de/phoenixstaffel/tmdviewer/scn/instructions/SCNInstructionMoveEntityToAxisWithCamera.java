package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Moves the entity to a specific coordinate on a specified axis.
 */
@SuppressWarnings("unused")
public class SCNInstructionMoveEntityToAxisWithCamera implements SCNInstruction {
    private static final byte FIRST = 0x72;

    private byte entity;
    private short position;
    private byte axis; // 0 = X, 1 = Z(up), 2 = Y
    private byte speed;

    public SCNInstructionMoveEntityToAxisWithCamera(SCNFile file) throws IOException {
        entity = file.readByte();
        position = file.readShort();
        axis = file.readByte();
        speed = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "entityMoveToAxisWithCamera " + Byte.toUnsignedInt(entity) + " " + position + " " + axis + " " + speed;
    }
}
