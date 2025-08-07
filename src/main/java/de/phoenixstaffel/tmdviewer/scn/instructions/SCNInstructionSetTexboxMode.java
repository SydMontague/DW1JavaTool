package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetTexboxMode implements SCNInstruction {
    private static final byte FIRST = 0x68;
    private byte empty;

    private byte mode;
    private byte delay;

    public SCNInstructionSetTexboxMode(SCNFile file) throws IOException {
        empty = file.readByte();
        mode = file.readByte();
        delay = file.readByte();
    }

    @Override
    public String getCode() {
        return "setTextboxMode " + mode + " " + delay;
    }
}
