package de.phoenixstaffel.tmdviewer.tim;

import java.awt.Color;

/**
 * Represents a TIM CLUT colour entry.
 * Each entry is 16 bit wide with 1 transparency control bit and 5 bits per RGB colour channel.
 */
public class TIMColor {
    private final boolean alpha;
    private final byte blue;
    private final byte green;
    private final byte red;
    
    private final short raw;
    
    public TIMColor(short value) {
        raw = value;
        
        alpha = (value & 0x8000) != 0;
        blue = (byte) ((value & 0b0111110000000000) >> 10);
        green = (byte) ((value & 0b0000001111100000) >> 5);
        red = (byte) (value & 0b0000000000011111);
    }
    
    public int asARBG() {
        if (raw == 0)
            return 0; // all channels 0, transparent colour
            
        if (raw == 0x8000)
            return 0xFF000000; // non-transparent black, per definition
            
        int a = alpha ? 0x80 : 0xFF; 
        int b = (blue << 3) + (blue >> 2);
        int r = (red << 3) + (red >> 2);
        int g = (green << 3) + (green >> 2);

        int outColor = 0;
        outColor |= (a << 24) & 0xFF000000;
        outColor |= (r << 16) & 0x00FF0000;
        outColor |= (g << 8) & 0x0000FF00;
        outColor |= (b << 0) & 0x000000FF;
        
        return outColor;
    }
    
    public Color asColor() {
        return new Color(asARBG(), true);
    }
    
    public short getRawValue() {
        return raw;
    }
    
    @Override
    public String toString() {
        return alpha + " " + blue + " " + green + " " + red;
    }
}
