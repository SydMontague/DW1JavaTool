package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown18 implements SCNInstruction {
    private static final byte FIRST = 0x18;
    
    private byte value1;
    
    private short count;
    private short[] values;
    
    public SCNInstructionUnknown18(SCNFile file) throws IOException {
        value1 = file.readByte();
        
        count = file.readShort();
        
        values = new short[count];
        
        for(int i = 0; i < count; i++)
            values[i] = file.readShort();

        //System.out.print("18 ");
        //System.out.print(Integer.toHexString(value1) + " ");
        //System.out.print(Integer.toHexString(count) + " ");
        //for(short v : values)
        //    System.out.print(Integer.toHexString(v) + " ");
        //System.out.println();
    }
}
