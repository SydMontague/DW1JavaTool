package de.phoenixstaffel.tmdviewer.tim;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.GameFile;

/**
 * Represents a file in which multiple TIM images are stored in a sequential order.
 */
public class TIMBatch extends GameFile {
    private List<TIMFile> tims = new ArrayList<>();
    
    public TIMBatch(File file) throws IOException {
        super(file);
        int i = 1;
        while (getChannel().position() != getChannel().size()) {
            try {
                tims.add(new TIMFile(getChannel(), file.getName() + "_" + i));
                i++;
            }
            catch (IllegalArgumentException e) {
                // we don't want to read non-TIM elements
            }
        }
    }
    
    public List<TIMFile> getImages() {
        return tims;
    }
    
    public void save() {
        for (TIMFile file : tims)
            for (int i = 0; i < file.getPaletteCount(); i++)
                file.save(new File("output/batch"), i);
    }
    
    public void saveAsTIM() {
        for (TIMFile file : tims)
            for (int i = 0; i < file.getPaletteCount(); i++)
                file.saveAsTIM();
    }
    
}
