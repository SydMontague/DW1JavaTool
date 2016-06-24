package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

//rotate X, rotate -X, translate Z, translate X
public class AnimationInstruction8A extends AnimationInstruction {

    public AnimationInstruction8A(MMDFile file, short val) throws IOException {
        super(file, val);

        int size = 3;
        if((val & 0x40) != 0)
            size++;
        if((val & 0x80) != 0)
            size++;
        values = new short[size];
        
        for(int i = 0; i < size; i++)
            values[i] = file.readShort();
    }
    
}
