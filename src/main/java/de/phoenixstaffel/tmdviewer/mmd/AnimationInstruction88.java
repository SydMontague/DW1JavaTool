package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

//rotate -X axis, translate Z, translate Y
public class AnimationInstruction88 extends AnimationInstruction {

    public AnimationInstruction88(MMDFile file, short val) throws IOException {
        super(file, val);

        int size = 2;
        
        if((val & 0x40) != 0)
            size++;
        if((val & 0x80) != 0)
            size++;
        
        values = new short[size];
        
        for(int i = 0; i < size; i++)
            values[i] = file.readShort();
    }
    
}
