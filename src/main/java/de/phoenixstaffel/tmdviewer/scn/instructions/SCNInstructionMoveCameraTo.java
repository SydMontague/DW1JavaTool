package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionMoveCameraTo implements SCNInstruction {
    private static final byte FIRST = 0x4F;

    private byte cameraSlowdown; // lower values -> faster
    private short positionX;
    private short positionY;

    public SCNInstructionMoveCameraTo(SCNFile file) throws IOException {
        cameraSlowdown = file.readByte();
        positionX = file.readShort();
        positionY = file.readShort();
    }

    @Override
    public String getCode() {
        return "moveCameraTo " + cameraSlowdown + " " + positionX + " " + positionY;
    }
}
