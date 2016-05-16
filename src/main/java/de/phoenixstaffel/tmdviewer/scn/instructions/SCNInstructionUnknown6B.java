package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknown6B implements SCNInstruction {
    private static final byte FIRST = 0x6B;
    
    private byte empty = 0;
    
    private List<Byte> values = new ArrayList<>();
    
    public SCNInstructionUnknown6B(SCNFile file) throws IOException {
        empty = file.readByte();
        
        byte value = file.readByte();
        
        while((value = file.readByte()) != -1)
        {
            values.add(value);
        }
        
        values.add((byte) -1);
        
        //System.out.println("Size: " + (values.size() + 1));
    }
}
