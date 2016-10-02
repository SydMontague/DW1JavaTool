package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionMoveBoulder implements SCNInstruction {
    private static final byte FIRST = 0x77;
    private byte empty;

    private short translateZ;
    private short translateY;

    public SCNInstructionMoveBoulder(SCNFile file) throws IOException {
        empty = file.readByte();
        translateZ = file.readShort();
        translateY = file.readShort();
    }

    @Override
    public String getCode() {
        return "moveBoulder " + translateY + " " + translateZ;
    }
}
