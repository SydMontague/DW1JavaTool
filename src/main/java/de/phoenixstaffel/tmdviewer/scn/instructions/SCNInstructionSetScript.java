package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetScript implements SCNInstruction {
    private static final byte FIRST = (byte) 0xFB;
    private byte empty;

    private short scriptId;
    private short mapId;

    public SCNInstructionSetScript(SCNFile file) throws IOException {
        empty = file.readByte();
        scriptId = file.readShort();
        mapId = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "setScript " + scriptId + " " + mapId;
    }
}
