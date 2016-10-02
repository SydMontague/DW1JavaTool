package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * sets a trigger bit to 0
 * first affected byte is 0xC1596D
 */
@SuppressWarnings("unused")
public class SCNInstructionUnsetTrigger implements SCNInstruction {
    private static final byte FIRST = (byte) 0x1D;
    private byte empty;

    private short bit;

    public SCNInstructionUnsetTrigger(SCNFile file) throws IOException {
        empty = file.readByte();
        bit = file.readShort();
    }

    @Override
    public String getCode() {
        return "unsetTrigger " + bit;
    }
}
