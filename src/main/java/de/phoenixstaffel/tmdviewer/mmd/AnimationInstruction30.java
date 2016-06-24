package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

//something with textures?
public class AnimationInstruction30 extends AnimationInstruction {

    public AnimationInstruction30(MMDFile file, short val) throws IOException {
        super(file, val);

        int size = 3;
        values = new short[size];
        
        for(int i = 0; i < size; i++)
            values[i] = file.readShort();
    }
    
}
