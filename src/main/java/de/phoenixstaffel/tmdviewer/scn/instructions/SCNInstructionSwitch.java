package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Switch case statement.
 * Uses a given pstat as input.
 * Number of cases is given, as well as pointer to the certain cases.
 */
@SuppressWarnings("unused")
public class SCNInstructionSwitch implements SCNInstruction {
    private static final byte FIRST = 0x18;

    private byte pstat;
    private short count;
    private short[] casePointer;

    public SCNInstructionSwitch(SCNFile file) throws IOException {
        pstat = file.readByte();

        count = file.readShort();

        casePointer = new short[count];

        for (int i = 0; i < count; i++)
            casePointer[i] = file.readShort();
    }

    @Override
    public String getCode() {
        StringBuilder b = new StringBuilder("switch ");

        b.append(pstat).append(" case ");

        for (short p : casePointer)
            b.append(p).append(" ");

        return b.toString();
    }
}
