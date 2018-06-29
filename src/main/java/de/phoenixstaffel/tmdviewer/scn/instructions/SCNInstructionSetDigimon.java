package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetDigimon implements SCNInstruction {
    private static final byte FIRST = 0x47;

    private byte typeId;
    private byte entityId;
    private byte autotalk;
    
    public SCNInstructionSetDigimon(SCNFile file) throws IOException {
        typeId = file.readByte();
        entityId = file.readByte();
        autotalk = file.readByte();
    }

    @Override
    public String getCode() {
        return "setDigimon " + Byte.toUnsignedInt(typeId) + " " + Byte.toUnsignedInt(entityId) + " " + autotalk;
    }
}
