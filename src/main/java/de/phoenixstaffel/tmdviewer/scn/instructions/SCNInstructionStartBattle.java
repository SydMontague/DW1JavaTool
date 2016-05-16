package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionStartBattle implements SCNInstruction {
    private static final byte FIRST = 0x66;
    private byte empty;
    
    public SCNInstructionStartBattle(SCNFile file) throws IOException {
        empty = file.readByte();
    }
    
}
