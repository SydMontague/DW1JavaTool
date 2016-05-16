package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionStoreRandom implements SCNInstruction {
    private static final byte FIRST = 0x24;
    
    private byte empty;
    private byte target;
    private byte upperLimit;
    
    public SCNInstructionStoreRandom(SCNFile file) throws IOException {
        empty = file.readByte();
        target = file.readByte();
        upperLimit = file.readByte();
    }
}
