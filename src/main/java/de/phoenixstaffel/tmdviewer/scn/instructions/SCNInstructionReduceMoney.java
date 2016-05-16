package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionReduceMoney implements SCNInstruction {
    private static final byte FIRST = 0x2B;
    
    private byte empty; //does nothing
    private int value;
    
    public SCNInstructionReduceMoney(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readInt();
    }
}
