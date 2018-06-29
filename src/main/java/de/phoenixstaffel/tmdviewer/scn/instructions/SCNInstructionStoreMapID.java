package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionStoreMapID implements SCNInstruction {
    private static final byte FIRST = 0x21;

    private byte pstat;

    public SCNInstructionStoreMapID(SCNFile file) throws IOException {
        pstat = file.readByte();
    }

    @Override
    public String getCode() {
        return "storeMapID " + pstat;
    }
}
