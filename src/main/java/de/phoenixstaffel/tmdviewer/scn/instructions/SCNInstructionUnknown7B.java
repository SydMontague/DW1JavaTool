package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnknown7B implements SCNInstruction {
    private static final byte FIRST = 0x7B;
    private byte empty;

    private short value;

    public SCNInstructionUnknown7B(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "unknown7B " + empty + " " + value;
    }
}
