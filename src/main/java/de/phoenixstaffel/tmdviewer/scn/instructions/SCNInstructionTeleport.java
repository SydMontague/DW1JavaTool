package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Teleports you to a specified map, like Birdramon's transport would. <br />
 * The 1st byte defines the memory address in which the target screen is written into.
 */
@SuppressWarnings("unused")
public class SCNInstructionTeleport implements SCNInstruction {
    private static final byte FIRST = 0x58;

    private byte pstat;

    public SCNInstructionTeleport(SCNFile file) throws IOException {
        pstat = file.readByte();
    }

    @Override
    public String getCode() {
        return "teleport " + Byte.toUnsignedInt(pstat);
    }
}
