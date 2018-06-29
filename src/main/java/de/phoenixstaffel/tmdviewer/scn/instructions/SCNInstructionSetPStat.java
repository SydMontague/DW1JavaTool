package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

//0xC159D1 to 0xC15AD0
/**
 * Sets a "player stat" to the given value.
 * Player stats are indexed bytes starting at 0xC159D1
 */
@SuppressWarnings("unused")
public class SCNInstructionSetPStat implements SCNInstruction {
    private static final byte FIRST = 0x1E;
    private byte empty;

    private byte pstat;
    private byte value;

    public SCNInstructionSetPStat(SCNFile file) throws IOException {
        empty = file.readByte();
        pstat = file.readByte();
        value = file.readByte();
    }

    @Override
    public String getCode() {
        return "setPStat " + Byte.toUnsignedInt(pstat) + " " + value;
    }
}
