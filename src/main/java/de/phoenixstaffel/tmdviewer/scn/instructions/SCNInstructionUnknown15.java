package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown15 implements SCNInstruction {
    private static final byte FIRST = 0x15;
    private byte empty;
    
    public SCNInstructionUnknown15(SCNFile file) throws IOException {
        empty = file.readByte();
        //System.out.println(Integer.toHexString(FIRST) + " " + Integer.toHexString(empty) + " " + file.getChannel().position());
    }
}
