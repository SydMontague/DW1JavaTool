package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Stores date at the given PStat, takes 4 bytes
 */
@SuppressWarnings("unused")
public class SCNInstructionStoreDate implements SCNInstruction {
    private static final byte FIRST = 0x25;

    private byte pstat;

    public SCNInstructionStoreDate(SCNFile file) throws IOException {
        pstat = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "storeDate " + pstat;
    }
}
