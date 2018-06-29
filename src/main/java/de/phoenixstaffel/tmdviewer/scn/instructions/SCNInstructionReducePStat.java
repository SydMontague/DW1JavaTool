package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionReducePStat implements SCNInstruction {
    private static final byte FIRST = 0x20;
    private byte empty;

    private byte pstat;
    private byte value;

    public SCNInstructionReducePStat(SCNFile file) throws IOException {
        empty = file.readByte();
        pstat = file.readByte();
        value = file.readByte();
    }

    @Override
    public String getCode() {
        return "reducePStat " + Byte.toUnsignedInt(pstat) + " " + value;
    }
}
