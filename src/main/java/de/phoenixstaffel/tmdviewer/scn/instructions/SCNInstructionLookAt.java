package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionLookAt implements SCNInstruction {
    public static final byte FIRST = 0x4C;
    private byte empty;
    private byte entity; //who gets rotated
    private byte target; //at whom
    
    public SCNInstructionLookAt(SCNFile file) throws IOException {
        empty = file.readByte();
        entity = file.readByte();
        target = file.readByte();
    }
}
