package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionLoadDigimon implements SCNInstruction {
    private static final byte FIRST = 0x46;
    
    private byte digimonId;
    
    public SCNInstructionLoadDigimon(SCNFile file) throws IOException {
        digimonId = file.readByte();
    }
}
