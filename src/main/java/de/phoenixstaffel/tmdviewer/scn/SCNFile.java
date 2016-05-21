package de.phoenixstaffel.tmdviewer.scn;

import java.io.File;
import java.io.IOException;

import de.phoenixstaffel.tmdviewer.GameFile;

public class SCNFile extends GameFile {

    //Section 0 defines Digimon spawns, maps and stuff
    
    private int[] pointers = new int[223]; //fixed number of sections in the file
    
    private SCNSection[] sections = new SCNSection[223];
    
    public SCNFile(File file) throws IOException {
        super(file, file.getName());
        
        for(int i = 0; i < pointers.length; i++)
            pointers[i] = readInt();
        
        for(int i = 0; i < 222; i++) //last pointer points to EOF
        {
            //System.out.println("LARGE AND BIG " + i + " " + pointers[i]);
            
            getChannel().position(pointers[i]);
            sections[i] = new SCNSection(this, i+1 < pointers.length ? pointers[i+1] : getChannel().size());
        }
    }
    
}
