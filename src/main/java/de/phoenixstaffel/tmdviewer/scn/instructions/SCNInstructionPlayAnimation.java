package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionPlayAnimation implements SCNInstruction {
    private static final byte FIRST = 0x56;
    private byte empty;

    private byte entity;
    private byte animation;

    public SCNInstructionPlayAnimation(SCNFile file) throws IOException {
        empty = file.readByte();
        entity = file.readByte();
        animation = file.readByte();
    }

    @Override
    public String getCode() {
        return "playAnimation " + Byte.toUnsignedInt(entity) + " " + animation;
    }
}
