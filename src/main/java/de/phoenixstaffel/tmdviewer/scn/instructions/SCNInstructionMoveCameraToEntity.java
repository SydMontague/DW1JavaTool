package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionMoveCameraToEntity implements SCNInstruction {
    private static final byte FIRST = 0x50;
    private byte empty;

    private byte entity;
    private byte speed;

    public SCNInstructionMoveCameraToEntity(SCNFile file) throws IOException {
        empty = file.readByte();
        entity = file.readByte();
        speed = file.readByte();
    }

    @Override
    public String getCode() {
        return "moveCameraToEntity " + Byte.toUnsignedInt(entity) + " " + speed;
    }
}
