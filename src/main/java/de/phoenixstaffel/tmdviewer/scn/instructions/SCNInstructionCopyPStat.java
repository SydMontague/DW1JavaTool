package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionCopyPStat implements SCNInstruction {
    private static final byte FIRST = 0x7A;
    private byte empty;

    private byte source;
    private byte target;

    public SCNInstructionCopyPStat(SCNFile file) throws IOException {
        empty = file.readByte();
        source = file.readByte();
        target = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "copyPStat " + source + " " + target;
    }
}
