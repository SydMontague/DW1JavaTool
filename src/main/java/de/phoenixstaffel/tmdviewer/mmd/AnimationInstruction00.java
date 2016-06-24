package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

//something with "at frame X do this"
public class AnimationInstruction00 extends AnimationInstruction {

    public AnimationInstruction00(MMDFile file, short val) throws IOException {
        super(file, val);
        
        values = new short[0];
    }
    
}
