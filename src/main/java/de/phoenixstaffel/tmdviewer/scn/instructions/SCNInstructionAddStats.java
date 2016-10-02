package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionAddStats implements SCNInstruction {
    private static final byte FIRST = 0x35;

    private ModifyStats stat;
    private short value;

    public SCNInstructionAddStats(SCNFile file) throws IOException {
        stat = ModifyStats.get(file.readByte());
        value = file.readShort();
    }

    @Override
    public String getCode() {
        return "addStats " + stat + " " + value;
    }
}
