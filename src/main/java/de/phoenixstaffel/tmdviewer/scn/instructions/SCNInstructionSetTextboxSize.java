package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetTextboxSize implements SCNInstruction {
    private static final byte FIRST = 0x26;
    private byte empty;

    private byte width;
    private byte height;

    public SCNInstructionSetTextboxSize(SCNFile file) throws IOException {
        empty = file.readByte();
        width = file.readByte();
        height = file.readByte();
    }

    @Override
    public String getCode() {
        return "setTextboxSize " + width + " " + height;
    }
}
