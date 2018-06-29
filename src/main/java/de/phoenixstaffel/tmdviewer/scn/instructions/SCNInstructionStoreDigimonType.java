package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionStoreDigimonType implements SCNInstruction {
    private static final byte FIRST = 0x22;

    private byte pstat;

    public SCNInstructionStoreDigimonType(SCNFile file) throws IOException {
        pstat = file.readByte();
    }

    @Override
    public String getCode() {
        return "storeDigimonType " + Byte.toUnsignedInt(pstat);
    }
}
