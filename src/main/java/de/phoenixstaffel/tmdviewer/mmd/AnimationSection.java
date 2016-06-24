package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class AnimationSection {
    private static final int OBJ_GROUPS = 21; //TODO figure out where they are defined
    
    private short frames;
    
    private List<AnimationLocation> location = new ArrayList<>();
    private List<AnimationInstruction> instructions = new ArrayList<>();
    
    public AnimationSection(MMDFile parent) throws IOException {

        System.out.println(parent.getChannel().position());
        frames = parent.readShort();

        for(int i = 0; i < OBJ_GROUPS; i++)
            location.add(new AnimationLocation(parent));
        
        AnimationInstruction instr = null;
        while(!(instr instanceof AnimationInstructionEnd) && parent.getChannel().position() < parent.getChannel().size()) //)
        {
            instr = AnimationInstruction.craft(parent);
            instructions.add(instr);
        }
        
        /*-
        long start = parent.getChannel().position();

        List<Short> local = new ArrayList<>();
        short last = 0;
        short value = 0; 
        
        do{
            last = value;
            value = parent.readShort();
            
            if((value & 0xF000) == 0x8000 && local.size() > 0)
            {
                instructions.add(new AnimationInstruction(local));
                local.clear();
            }
            
            local.add(value);
            
        } while(!(last == 1 && value == 0));
        
        if(local.size() > 0)
            instructions.add(new AnimationInstruction(local));
        
        */
        //System.out.println(frames);
        
        System.out.println(parent.getChannel().position());
        for(AnimationInstruction a : instructions)
            a.print();
        
    }
}