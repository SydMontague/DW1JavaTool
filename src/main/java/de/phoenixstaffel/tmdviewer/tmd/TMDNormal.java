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
    
    private float normalX;
    private float normalY;
    private float normalZ;
    private short pad;
    
    protected TMDNormal() {
        normalX = 0;
        normalY = 0;
        normalZ = 0;
        pad = 0;
    }
    
    public TMDNormal(TMDFile parent) throws IOException {
        normalX = parent.readShort() / 4096.f;
        normalY = parent.readShort() / 4096.f;
        normalZ = parent.readShort() / 4096.f;
        pad = parent.readShort();
    }
    
    public void render() {
        glNormal3f(normalX, normalY, normalZ);
    }
    
    @Override
    public String toString() {
        return "X: " + normalX + " Y: " + normalY + " Z: " + normalZ + " Pad: " + pad;
    }
    
    public float getX() {
        return normalX;
    }
    
    public float getY() {
        return normalY;
    }
    
    public float getZ() {
        return normalZ;
    }
}
