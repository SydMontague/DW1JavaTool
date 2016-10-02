package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionWarpTo implements SCNInstruction {
    private static final byte FIRST = 0x4B;

    private byte mapId;
    private byte spawnPoint;
    private byte activateTrigger; // this trigger gets activated, example: Frigimon's talk after passing out

    public SCNInstructionWarpTo(SCNFile file) throws IOException {
        mapId = file.readByte();
        spawnPoint = file.readByte();
        activateTrigger = file.readByte();
    }

    @Override
    public String getCode() {
        return "warpTo " + Byte.toUnsignedInt(mapId) + " " + spawnPoint + " " + Byte.toUnsignedInt(activateTrigger);
    }
}
