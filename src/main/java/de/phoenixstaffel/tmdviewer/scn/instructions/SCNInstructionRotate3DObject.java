package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Used for things like animating the doors in Greylord's.
 */
@SuppressWarnings("unused")
public class SCNInstructionRotate3DObject implements SCNInstruction {
    private static final byte FIRST = 0x70;

    private byte modelId;
    private byte empty; // unused?
    private byte rotation; // speed?

    public SCNInstructionRotate3DObject(SCNFile file) throws IOException {
        modelId = file.readByte();
        empty = file.readByte();
        rotation = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "rotate3DObject " + modelId + " " + rotation;
    }
}
