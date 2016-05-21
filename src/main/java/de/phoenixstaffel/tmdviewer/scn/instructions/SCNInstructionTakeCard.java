package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionTakeCard implements SCNInstruction {
    private static final byte FIRST = 0x30;
    
    private byte cardId;
    
    public SCNInstructionTakeCard(SCNFile file) throws IOException {
        cardId = file.readByte();
    }
}
