package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionSetScript implements SCNInstruction {
    private static final byte FIRST = (byte) 0xFB;

    private byte empty;
    private short scriptId;
    private short mapId;
    
    public SCNInstructionSetScript(SCNFile file) throws IOException {
        empty = file.readByte();
        scriptId = file.readShort();
        mapId = file.readShort();
        
        System.out.println(scriptId + " to " + mapId);
    }
}
