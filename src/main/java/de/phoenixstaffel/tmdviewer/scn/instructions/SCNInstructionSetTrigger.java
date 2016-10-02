package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetTrigger implements SCNInstruction {
    private static final byte FIRST = 0x1C;
    private byte empty;

    private short bit;

    public SCNInstructionSetTrigger(SCNFile file) throws IOException {
        empty = file.readByte();
        bit = file.readShort();
    }

    @Override
    public String getCode() {
        return "setTrigger " + bit;
    }
}
