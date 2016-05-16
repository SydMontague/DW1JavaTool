package de.phoenixstaffel.tmdviewer.tim;

import java.io.IOException;

class TIMPalette {
    
    private TIMColor[] colors;
    
    public TIMPalette(TIMFile image) throws IOException {
        colors = new TIMColor[image.getColorsPerPalette()];
        
        for (int i = 0; i < image.getColorsPerPalette(); i++)
            colors[i] = new TIMColor(image.readShort());
    }
    
    public TIMColor getColor(int index) {
        return colors[index & 0xFF];
    }

    protected TIMColor[] getColors() {
        return colors;
    }
}