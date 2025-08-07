package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSectionOnExit implements SCNInstruction {
    private static final byte FIRST = 0x7B;
    private byte trigger;

    public SCNInstructionSectionOnExit(SCNFile file) throws IOException {
        trigger = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "sectionOnExit " + trigger;
    }
}
