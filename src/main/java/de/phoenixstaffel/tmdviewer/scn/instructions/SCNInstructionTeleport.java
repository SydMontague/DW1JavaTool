package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionTeleport implements SCNInstruction {
    private static final byte FIRST = 0x58;
    
    private byte target; //TODO map targets
    //TODO check whether targets are consistent at different maps
    
    public SCNInstructionTeleport(SCNFile file) throws IOException {
        target = file.readByte();
    }
}
