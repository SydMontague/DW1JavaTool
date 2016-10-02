package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionAddMoney implements SCNInstruction {
    private static final byte FIRST = 0x2A;

    private byte empty; // does nothing
    private int value;

    public SCNInstructionAddMoney(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readInt();
    }
    
    @Override
    public String getCode() {
        return "addMoney " + value;
    }
}
