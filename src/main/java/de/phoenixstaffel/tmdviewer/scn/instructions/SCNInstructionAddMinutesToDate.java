package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionAddMinutesToDate implements SCNInstruction {
    private static final byte FIRST = 0x38;

    private byte pstat;
    private int value;

    public SCNInstructionAddMinutesToDate(SCNFile file) throws IOException {
        pstat = file.readByte();
        value = file.readInt();
    }
    
    @Override
    public String getCode() {
        return "addMinutesToDateAt " + pstat + " " + value;
    }
}
