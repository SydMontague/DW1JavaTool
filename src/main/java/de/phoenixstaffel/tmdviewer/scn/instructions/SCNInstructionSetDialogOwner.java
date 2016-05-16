package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

//TODO probably "set dialogue character" - source Romsstar
public class SCNInstructionSetDialogOwner implements SCNInstruction {
    private static final byte FIRST = 0x1B;
    
    private byte value;
    
    public SCNInstructionSetDialogOwner(SCNFile file) throws IOException {
        value = file.readByte();
    }
}
