package de.phoenixstaffel.tmdviewer.scn;

import java.io.File;
import java.io.IOException;

import de.phoenixstaffel.tmdviewer.GameFile;

public class SCNFile extends GameFile {
    private long[] pointers;
    private SCNScript[] sections;
    
    public SCNFile(File file, int scripts) throws IOException {
        super(file, file.getName());
        
        if (scripts == 1) {
            pointers = new long[2];
            sections = new SCNScript[2];
            pointers[0] = 0;
            pointers[1] = getChannel().size();
        }
        else {
            pointers = new long[scripts];
            sections = new SCNScript[scripts];
            
            for (int i = 0; i < pointers.length; i++)
                pointers[i] = readInt();
        }
        
        for (int i = 0; i < pointers.length - 1; i++) // last pointer points to EOF
        {

            System.out.println("Script " + i + " " + pointers[i]);
            getChannel().position(pointers[i]);
            try {
                sections[i] = new SCNScript(this, i + 1 < pointers.length ? pointers[i + 1] : getChannel().size());
            }
            catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error while loading Script #" + i + ". Maybe it is malformatted?");
            }
        }
    }
    
}
