package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionGiveItem implements SCNInstruction {
    private static final byte FIRST = 0x28;
    private byte empty;

    private byte itemId;
    private short amount;

    public SCNInstructionGiveItem(SCNFile file) throws IOException {
        empty = file.readByte();
        itemId = file.readByte();
        amount = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "giveItem " + itemId + " " + amount;
    }
}
