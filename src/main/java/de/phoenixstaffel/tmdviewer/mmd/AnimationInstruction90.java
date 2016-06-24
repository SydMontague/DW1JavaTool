package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

public class AnimationInstruction90 extends AnimationInstruction {

    public AnimationInstruction90(MMDFile file, short val) throws IOException {
        super(file, val);

        int size = 2;
        values = new short[size];
        
        for(int i = 0; i < size; i++)
            values[i] = file.readShort();
    }
    
}
