package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown30 implements SCNInstruction {
    private static final byte FIRST = 0x30;
    
    private byte empty;
    
    public SCNInstructionUnknown30(SCNFile file) throws IOException {
        empty = file.readByte();
    }
}
