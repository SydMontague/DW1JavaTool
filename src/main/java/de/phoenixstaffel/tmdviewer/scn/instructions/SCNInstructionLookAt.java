package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionLookAt implements SCNInstruction {
    public static final byte FIRST = 0x4C;
    private byte empty;

    private byte entity; // who gets rotated
    private byte target; // to whom

    public SCNInstructionLookAt(SCNFile file) throws IOException {
        empty = file.readByte();
        entity = file.readByte();
        target = file.readByte();
    }

    @Override
    public String getCode() {
        return "entityLookAtEntity " + Byte.toUnsignedInt(entity) + " " + Byte.toUnsignedInt(target);
    }
}
