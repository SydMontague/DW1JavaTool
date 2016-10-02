package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetSelection implements SCNInstruction {
    private static final byte FIRST = 0x10;

    private byte numOptions;
    private short[] optionPointer;

    public SCNInstructionSetSelection(SCNFile file) throws IOException {
        numOptions = file.readByte();

        optionPointer = new short[numOptions];

        for (int i = 0; i < optionPointer.length; i++)
            optionPointer[i] = file.readShort();
    }
    
    @Override
    public String getCode() {
        StringBuilder b = new StringBuilder("setSelection ");
        
        for (short s : optionPointer)
            b.append(s).append(" ");

        return b.toString();
    }
}
