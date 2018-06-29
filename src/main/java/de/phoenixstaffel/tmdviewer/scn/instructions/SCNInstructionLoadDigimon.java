package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionLoadDigimon implements SCNInstruction {
    private static final byte FIRST = 0x46;

    private byte digimonId;

    public SCNInstructionLoadDigimon(SCNFile file) throws IOException {
        digimonId = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "loadDigimon " + Byte.toUnsignedInt(digimonId);
    }
}
