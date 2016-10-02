package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionDespawnBoulder implements SCNInstruction {
    private static final byte FIRST = 0x78;
    private byte empty;

    public SCNInstructionDespawnBoulder(SCNFile file) throws IOException {
        empty = file.readByte();
    }

    @Override
    public String getCode() {
        return "despawnBoulder";
    }
}
