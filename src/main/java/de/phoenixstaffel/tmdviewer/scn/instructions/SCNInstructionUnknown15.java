package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnknown15 implements SCNInstruction {
    private static final byte FIRST = 0x15;
    private byte empty;

    public SCNInstructionUnknown15(SCNFile file) throws IOException {
        empty = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "unknown15 " + empty;
    }
}
