package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionJumpAndLinkToFile implements SCNInstruction {
    private static final byte FIRST = 0x14;
    private byte empty;
    
    private short script;
    private short section;
    
    public SCNInstructionJumpAndLinkToFile(SCNFile file) throws IOException {
        empty = file.readByte();
        script = file.readShort();
        section = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "jumpAndLinkToFile " + script + " " + section;
    }
}
