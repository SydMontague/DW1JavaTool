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
        red = (byte) ((value & 0b0000000000011111) >> 0);
    }
    
    public int asARBG() {
        if (raw == 0)
            return 0; // all channels 0, transparent colour
            
        if (raw == 0x8000)
            return 0xFF000000; // non-transparent black, per definition
            
        int a = alpha ? 0xFF : 0xFF; //supposed to be 0x80 : 0xFF, but the game seems to only use alpha bit = 1
        int r = (red * 8);
        int g = (green * 8);
        int b = (blue * 8);
        
        return (a << 24) + (r << 16) + (g << 8) + (b << 0);
    }
    
    public Color asColor() {
        int argb = asARBG();
        
        return new Color(argb & 0x00FF0000, argb & 0x0000FF00, argb & 0x000000FF, argb & 0xFF000000);
    }
    
    public short getRawValue() {
        return raw;
    }
    
    @Override
    public String toString() {
        return alpha + " " + blue + " " + green + " " + red;
    }
}
