package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetAutotalk implements SCNInstruction {
    private static final byte FIRST = 0x6A;
    private byte empty;

    private byte entity;
    private byte value;

    public SCNInstructionSetAutotalk(SCNFile file) throws IOException {
        empty = file.readByte();
        entity = file.readByte();
        value = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "setAutotalk " + Byte.toUnsignedInt(entity) + " " + value;
    }
}
