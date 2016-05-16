package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

//TODO something whe you open a textbox, sets 0xB8C972, 0xB8C974 and 0xB8C976
public class SCNInstructionUnknown55 implements SCNInstruction {
    private static final byte FIRST = 0x55;
    
    private byte empty;
    private short value;
    private short value2;
    private short value3;
    
    public SCNInstructionUnknown55(SCNFile file) throws IOException {
        empty = file.readByte();
        value = file.readShort();
        value2 = file.readShort();
        value3 = file.readShort();
    }
}
