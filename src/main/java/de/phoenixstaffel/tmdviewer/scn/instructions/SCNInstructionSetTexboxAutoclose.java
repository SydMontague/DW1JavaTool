package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetTexboxAutoclose implements SCNInstruction {
    private static final byte FIRST = 0x68;
    private byte empty;

    private short delay;

    public SCNInstructionSetTexboxAutoclose(SCNFile file) throws IOException {
        empty = file.readByte();
        delay = file.readShort();
    }

    @Override
    public String getCode() {
        return "setTextboxAutoclose " + delay;
    }
}
