package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetObjectVisibility implements SCNInstruction {
    private static final byte FIRST = 0x57;
    private byte empty;

    private byte objectId;
    private byte invisible; // 1 = set invisble, rest = set visible

    public SCNInstructionSetObjectVisibility(SCNFile file) throws IOException {
        empty = file.readByte();
        objectId = file.readByte();
        invisible = file.readByte();
    }

    @Override
    public String getCode() {
        return "setObjVisibility " + objectId + " " + invisible;
    }
}
