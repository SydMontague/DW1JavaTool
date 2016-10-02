package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

//TODO move sprite object
@SuppressWarnings("unused")
public class SCNInstructionMoveObjectTo implements SCNInstruction {
    private static final byte FIRST = 0x71;

    private byte value1; // TODO nothing? wrong values cause crash
    private byte value2; // object modified
    private byte value3; // TODO nothing?
    private byte value4; // animation speed
    private byte value5; // TODO nothing?
    private short positionX;
    private short positionY;

    public SCNInstructionMoveObjectTo(SCNFile file) throws IOException {
        value1 = file.readByte();
        value2 = file.readByte();
        value3 = file.readByte();
        value4 = file.readByte();
        value5 = file.readByte();
        positionX = file.readShort();
        positionY = file.readShort();
    }

    @Override
    public String getCode() {
        return "moveObjectTo " + value1 + " " + value2 + " " + value3 + " " + value4 + " " + value5 + " " + positionX
                + " " + positionY;
    }
}
