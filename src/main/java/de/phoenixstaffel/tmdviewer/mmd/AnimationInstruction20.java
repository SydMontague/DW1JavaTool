package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

//something with "jump to"? aka cyclic
public class AnimationInstruction20 extends AnimationInstruction {

    public AnimationInstruction20(MMDFile file, short val) throws IOException {
        super(file, val);

        int size = 1;
        values = new short[size];
        
        for(int i = 0; i < size; i++)
            values[i] = file.readShort();
    }
    
}
