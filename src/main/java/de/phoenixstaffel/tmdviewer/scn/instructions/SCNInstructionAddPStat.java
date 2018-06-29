package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionAddPStat implements SCNInstruction {
    private static final byte FIRST = 0x1F;
    private byte empty;

    private byte pstat;
    private byte value;

    public SCNInstructionAddPStat(SCNFile file) throws IOException {
        empty = file.readByte();
        pstat = file.readByte();
        value = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "addToPStat " + Byte.toUnsignedInt(pstat) + " " + value;
    }
}
