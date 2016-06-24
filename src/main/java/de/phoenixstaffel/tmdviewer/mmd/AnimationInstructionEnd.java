package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

public class AnimationInstructionEnd extends AnimationInstruction {

    public AnimationInstructionEnd(MMDFile file, short val) throws IOException {
        super(file, val);
        
        values = new short[0];
    }
    
}
