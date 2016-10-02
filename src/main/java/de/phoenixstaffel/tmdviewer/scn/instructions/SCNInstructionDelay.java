package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionDelay implements SCNInstruction {
    private static final byte FIRST = 0x67;
    private byte empty;

    private short duration;

    public SCNInstructionDelay(SCNFile file) throws IOException {
        empty = file.readByte();
        duration = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "delay " + duration;
    }
}
