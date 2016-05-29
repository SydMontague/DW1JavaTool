package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown79 implements SCNInstruction {
    private static final byte FIRST = 0x79;
    
    private byte digimonId;
    
    public SCNInstructionUnknown79(SCNFile file) throws IOException {
        digimonId = file.readByte();
    }
}
