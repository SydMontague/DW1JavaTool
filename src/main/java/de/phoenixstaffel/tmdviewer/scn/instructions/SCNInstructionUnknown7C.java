package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnknown7C implements SCNInstruction {
    private static final byte FIRST = 0x7C;
    private byte empty;

    private short value;
    private short value2;
    private short value3;

    public SCNInstructionUnknown7C(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readShort();
        value2 = file.readShort();
        value3 = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "unknown7C " + empty + " " + value + " " + value2 + " " + value3;
    }
}
