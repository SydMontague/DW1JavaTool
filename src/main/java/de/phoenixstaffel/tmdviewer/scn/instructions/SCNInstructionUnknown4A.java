package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnknown4A implements SCNInstruction {
    private static final byte FIRST = 0x4A;
    private byte empty;

    public SCNInstructionUnknown4A(SCNFile file) throws IOException {
        empty = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "unknown4A " + empty;
    }
}
