package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionRemoveItem implements SCNInstruction {
    private static final byte FIRST = 0x29;
    private byte empty;

    private byte itemId;
    private byte amount;

    public SCNInstructionRemoveItem(SCNFile file) throws IOException {
        empty = file.readByte();
        itemId = file.readByte();
        amount = file.readByte();
    }

    @Override
    public String getCode() {
        return "removeItem " + itemId + " " + amount;
    }
}
