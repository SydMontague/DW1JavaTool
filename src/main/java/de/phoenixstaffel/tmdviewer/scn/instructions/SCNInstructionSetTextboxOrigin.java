package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionSetTextboxOrigin implements SCNInstruction {
    private static final byte FIRST = 0x55;
    
    private byte empty;
    private short positionX;
    private short positionZ;
    private short positionY;
    
    public SCNInstructionSetTextboxOrigin(SCNFile file) throws IOException {
        empty = file.readByte();
        positionX = file.readShort();
        positionZ = file.readShort();
        positionY = file.readShort();
    }
}
