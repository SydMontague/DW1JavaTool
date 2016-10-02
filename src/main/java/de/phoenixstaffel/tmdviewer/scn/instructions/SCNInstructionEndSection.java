package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionEndSection implements SCNInstruction {
    private static final byte FIRST = (byte) 0xFE;
    private byte empty;

    public SCNInstructionEndSection(SCNFile file) throws IOException {
        empty = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "endSection";
    }
}
