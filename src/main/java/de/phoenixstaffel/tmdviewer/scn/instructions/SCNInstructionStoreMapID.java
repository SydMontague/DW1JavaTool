package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionStoreMapID implements SCNInstruction {
    private static final byte FIRST = 0x21;

    private byte mapid;

    public SCNInstructionStoreMapID(SCNFile file) throws IOException {
        mapid = file.readByte();
    }

    @Override
    public String getCode() {
        return "storeMapID " + mapid;
    }
}
