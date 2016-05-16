package de.phoenixstaffel.tmdviewer.tmd;

import static org.lwjgl.opengl.GL11.glNormal3f;

import java.io.IOException;

public class TMDNormal {
    public static final int SIZE = 8;
    public static final TMDNormal EMPTY_NORMAL = new TMDNormal() {
        @Override
        public void render() {
        }
    };
    
    private short normalX;
    private short normalY;
    private short normalZ;
    private short pad;
    
    protected TMDNormal() {
        normalX = 0;
        normalY = 0;
        normalZ = 0;
        pad = 0;
    }
    
    public TMDNormal(TMDFile parent) throws IOException {
        normalX = parent.readShort();
        normalY = parent.readShort();
        normalZ = parent.readShort();
        pad = parent.readShort();
    }
    
    public void render() {
        glNormal3f(normalX / 100f, normalY / 100f, normalZ / 100f);
    }
    
    @Override
    public String toString() {
        return "X: " + normalX + " Y: " + normalY + " Z: " + normalZ + " Pad: " + pad;
    }
}
