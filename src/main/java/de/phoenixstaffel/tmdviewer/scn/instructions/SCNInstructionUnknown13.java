package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnknown13 implements SCNInstruction {
    private static final byte FIRST = 0x13;
    private byte empty;

    private short value;

    public SCNInstructionUnknown13(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "unknown13 " + empty + " " + value;
    }
}
