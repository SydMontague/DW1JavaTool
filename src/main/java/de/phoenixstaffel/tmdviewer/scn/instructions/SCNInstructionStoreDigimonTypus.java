package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * value = 0 - other values store something else...
 */
@SuppressWarnings("unused")
public class SCNInstructionStoreDigimonTypus implements SCNInstruction {
    private static final byte FIRST = 0x3F;
    private byte empty;

    private byte value; // TODO find use
    private byte pstat;

    public SCNInstructionStoreDigimonTypus(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readByte();
        pstat = file.readByte();
    }

    @Override
    public String getCode() {
        return "storeDigimonValue " + value + " " + Byte.toUnsignedInt(pstat);
    }
}
