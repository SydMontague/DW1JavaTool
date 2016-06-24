package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

//rotate x, rotate y, rotate z, translate X, translate Y
public class AnimationInstruction8E extends AnimationInstruction {

    public AnimationInstruction8E(MMDFile file, short val) throws IOException {
        super(file, val);

        int size = 4;
        
        if((val & 0x40) != 0)
            size++;
        if((val & 0x80) != 0)
            size++;

        values = new short[size];
        
        for(int i = 0; i < size; i++)
            values[i] = file.readShort();
    }
    
}
