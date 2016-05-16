package de.phoenixstaffel.tmdviewer.mmd;

import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.GameFile;
import de.phoenixstaffel.tmdviewer.tmd.TMDFile;

public class MMDFile extends GameFile {
    private int header_1;
    private int after_tmd_pointer;
    
    private TMDFile model;
    private List<Integer> animationPointer = new ArrayList<>();
    private List<UnknownSection> stuff = new ArrayList<>();
    
    public MMDFile(File file) throws IOException {
        super(file);
        
        header_1 = readInt();
        
        if(header_1 != 0x00000008)
            throw new IllegalArgumentException("The given file does not point to a MMD File!");
        
        after_tmd_pointer = readInt();
        
        model = new TMDFile(getChannel());
        System.out.println("Target: " + after_tmd_pointer + " Obj Count: " + model.getObjectCount() + " First: " + readInt(after_tmd_pointer));

        int first = readInt(after_tmd_pointer);
        
        for(int i = 0; i < first / 4; i++)
        {
            animationPointer.add(readInt());
            //System.out.println(readInt(after_tmd_pointer + i * 4));
            //int address = after_tmd_pointer + readInt(after_tmd_pointer + i * 4);
            //stuff.add(new UnknownSection(this, address));
            
        }
        
        while(getChannel().position() < getChannel().size())
        {
            stuff.add(new UnknownSection(this));
        }
    }

    public TMDFile getModel() {
        return model;
    }
}


class UnknownSection {
    private static final int OBJ_GROUPS = 1;
    
    private short frames;
    
    private List<AnimationLocation> location = new ArrayList<>();
    
    public UnknownSection(GameFile parent) throws IOException {
        
        frames = parent.readShort();

        for(int i = 0; i < OBJ_GROUPS; i++)
        {
            //location.add(new AnimationLocation(parent));
            for (int j = 0; j < 6; j++)
            {
                //System.out.format("%+06d ", parent.readShort());
            }
            //System.out.println();
        }
    }
}

class AnimationLocation {
    private short rotX;
    private short rotY;
    private short rotZ;
    private short locX;
    private short locY;
    private short locZ;
    
    public AnimationLocation(GameFile parent) throws IOException {
        rotX = parent.readShort();
        rotY = parent.readShort();
        rotZ = parent.readShort();
        locX = parent.readShort();
        locY = parent.readShort();
        locZ = parent.readShort();
    }
    
    @Override
    public String toString() {
        return rotX + " " + rotY + " " + rotZ + " " + locX + " "+ locY + " " + locZ;
    }
}