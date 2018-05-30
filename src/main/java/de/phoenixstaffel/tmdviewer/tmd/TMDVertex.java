package de.phoenixstaffel.tmdviewer.tmd;

import static org.lwjgl.opengl.GL11.glVertex3f;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.TMDViewer;

public class TMDVertex {
    public static final int SIZE = 8;
    public static final TMDVertex EMPTY_VERTEX = new TMDVertex() {
        @Override
        public void render() {
        }
    };
    
    private short locationX;
    private short locationY;
    private short locationZ;
    private short pad;
    
    protected TMDVertex() {
        locationX = 0;
        locationY = 0;
        locationZ = 0;
        pad = 0;
    }
    
    public TMDVertex(TMDFile parent) throws IOException {
        locationX = parent.readShort();
        locationY = parent.readShort();
        locationZ = parent.readShort();
        pad = parent.readShort();
    }
    
    public void render() {
        glVertex3f(locationX / TMDViewer.SCALE, locationY / TMDViewer.SCALE, locationZ / TMDViewer.SCALE);
    }
    
    @Override
    public String toString() {
        return "X: " + locationX + " Y: " + locationY + " Z: " + locationZ + " Pad: " + pad;
    }
    
    public short getX() {
        return locationX;
    }
    
    public short getY() {
        return locationY;
    }
    
    public short getZ() {
        return locationZ;
    }
}
