package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * It does just that... and nothing more
 */
@SuppressWarnings("unused")
public class SCNInstructionSpawnBoulder implements SCNInstruction {
    private static final byte FIRST = 0x76;
    private byte empty;

    public SCNInstructionSpawnBoulder(SCNFile file) throws IOException {
        empty = file.readByte();
    }

    @Override
    public String getCode() {
        return "spawnBoulder";
    }
}
