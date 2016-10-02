package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionAdvanceToDate implements SCNInstruction {
    private static final byte FIRST = 0x37;

    private byte pstat;

    public SCNInstructionAdvanceToDate(SCNFile file) throws IOException {
        pstat = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "advanceToDateAt " + pstat;
    }
}
