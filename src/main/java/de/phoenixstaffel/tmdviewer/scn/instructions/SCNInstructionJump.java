package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionJump implements SCNInstruction {
    private static final byte FIRST = 0x16;
    private byte empty;

    private short target;

    public SCNInstructionJump(SCNFile file) throws IOException {
        empty = file.readByte();
        target = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "jumpTo " + target;
    }

}
