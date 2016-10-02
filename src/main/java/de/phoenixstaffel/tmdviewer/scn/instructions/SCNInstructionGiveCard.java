package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionGiveCard implements SCNInstruction {
    private static final byte FIRST = 0x2F;

    private byte cardId;

    public SCNInstructionGiveCard(SCNFile file) throws IOException {
        cardId = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "giveCard " + cardId;
    }
}
