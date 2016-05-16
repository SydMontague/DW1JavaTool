package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionEntityWalkTo implements SCNInstruction {
    private static final byte FIRST = 0x4E;
    private byte second;
    private short positionX;
    private short positionY;
    private short sprint; //0 = walk slowly, 1 = sprint
    
    public SCNInstructionEntityWalkTo(SCNFile file) throws IOException {
        second = file.readByte();
        positionX = file.readShort();
        positionY = file.readShort();
        sprint = file.readShort();
    }
}
