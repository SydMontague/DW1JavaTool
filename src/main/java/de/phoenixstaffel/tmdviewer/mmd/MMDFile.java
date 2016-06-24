package de.phoenixstaffel.tmdviewer.mmd;

import java.awt.font.NumericShaper;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import javax.swing.text.NumberFormatter;

import de.phoenixstaffel.tmdviewer.GameFile;
import de.phoenixstaffel.tmdviewer.tmd.TMDFile;

public class MMDFile extends GameFile {
    private int header_1;
    private int after_tmd_pointer;
    
    private TMDFile model;
    private List<Integer> animationPointer = new ArrayList<>();
    private List<AnimationSection> stuff = new ArrayList<>();
    
    public MMDFile(File file) throws IOException {
        super(file);
        
        header_1 = readInt();
        
        if(header_1 != 0x00000008)
            throw new IllegalArgumentException("The given file does not point to a MMD File!");
        
        after_tmd_pointer = readInt();
        
        model = new TMDFile(getChannel());
        System.out.println("Target: " + after_tmd_pointer + " Obj Count: " + model.getObjectCount() + " First: " + readInt(after_tmd_pointer));

        int first = readInt(after_tmd_pointer);
        getChannel().position(after_tmd_pointer);
        for(int i = 0; i < first / 4; i++)
        {
            animationPointer.add(readInt());
        }
        
        for(int pointer : animationPointer) {

            getChannel().position(pointer + after_tmd_pointer);
            stuff.add(new AnimationSection(this));
            System.out.println();
        }
    }

    
    public TMDFile getModel() {
        return model;
    }
}