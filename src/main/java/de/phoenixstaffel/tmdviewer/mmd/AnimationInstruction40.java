package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

//play sound
public class AnimationInstruction40 extends AnimationInstruction {

    public AnimationInstruction40(MMDFile file, short val) throws IOException {
        super(file, val);

        int size = 1;
        values = new short[size];
        
        for(int i = 0; i < size; i++)
            values[i] = file.readShort();
    }
    
}
