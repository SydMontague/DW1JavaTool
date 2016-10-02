package de.phoenixstaffel.tmdviewer.scn;

import java.io.File;
import java.io.IOException;

import de.phoenixstaffel.tmdviewer.GameFile;

public class SCNFile extends GameFile {
    private long[] pointers;
    private SCNScript[] scripts;

    public SCNFile(File file, int numberScripts) throws IOException {
        super(file, file.getName());

        if (numberScripts == 1) {
            pointers = new long[2];
            scripts = new SCNScript[2];
            pointers[0] = 0;
            pointers[1] = getChannel().size();
        }
        else {
            pointers = new long[numberScripts];
            scripts = new SCNScript[numberScripts];

            for (int i = 0; i < pointers.length; i++)
                pointers[i] = readInt();
        }

        for (int i = 0; i < pointers.length - 1; i++) // last pointer points to EOF
        {
            getChannel().position(pointers[i]);
            try {
                scripts[i] = new SCNScript(this, i + 1 < pointers.length ? pointers[i + 1] : getChannel().size());
            }
            catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error while loading Script #" + i + ". Maybe it is malformatted?");
            }
        }
    }

    public SCNScript[] getScripts() {
        return scripts;
    }

    public SCNScript getScript(int id) {
        if (id > scripts.length)
            return null;

        return scripts[id];
    }
}
