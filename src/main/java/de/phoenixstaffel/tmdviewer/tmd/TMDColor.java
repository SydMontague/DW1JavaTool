package de.phoenixstaffel.tmdviewer.tmd;

import static org.lwjgl.opengl.GL11.glColor3b;

import java.io.IOException;

public class TMDColor {
    public static final int SIZE = 4;
    public static final TMDColor EMPTY_COLOR = new TMDColor() {
        @Override
        public void render() {
        }
    };
    
    private byte red;
    private byte green;
    private byte blue;
    private byte mode;
    
    protected TMDColor() {
        red = 0;
        green = 0;
        blue = 0;
        mode = 0;
    }
    
    public TMDColor(TMDFile parent) throws IOException {
        red = parent.readByte();
        green = parent.readByte();
        blue = parent.readByte();
        mode = parent.readByte();
    }
    
    public byte getMode() {
        return mode;
    }
    
    public void render() {
        glColor3b(red, green, blue);
    }
}
