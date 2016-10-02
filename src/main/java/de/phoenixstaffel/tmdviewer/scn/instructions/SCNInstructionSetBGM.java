package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetBGM implements SCNInstruction {
    private static final byte FIRST = 0x5D;

    private byte musicID;

    public SCNInstructionSetBGM(SCNFile file) throws IOException {
        musicID = file.readByte();
    }

    @Override
    public String getCode() {
        return "setBGM " + musicID;
    }
}
