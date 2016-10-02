package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnknown12 implements SCNInstruction {
    private static final byte FIRST = 0x12;
    private byte empty;

    public SCNInstructionUnknown12(SCNFile file) throws IOException {
        empty = file.readByte();
    }

    @Override
    public String getCode() {
        return "unknown12 " + empty;
    }
}
