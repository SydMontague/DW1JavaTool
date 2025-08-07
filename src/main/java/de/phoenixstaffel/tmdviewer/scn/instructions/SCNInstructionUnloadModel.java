package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionUnloadModel implements SCNInstruction {
    private static final byte FIRST = 0x79;

    private byte digimonId;

    public SCNInstructionUnloadModel(SCNFile file) throws IOException {
        digimonId = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "unloadModel " + digimonId;
    }
}
