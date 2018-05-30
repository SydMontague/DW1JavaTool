package de.phoenixstaffel.tmdviewer.tmd;

import static org.lwjgl.opengl.GL11.*;

import de.phoenixstaffel.tmdviewer.TMDViewer;

public class TMDUV {
    
    public static final TMDUV EMTPY_UV = new TMDUV((byte) 0, (byte) 0);
    
    private final short uvx;
    private final short uvy;
    
    protected TMDUV() {
        uvx = 0;
        uvy = 0;
    }
    
    public TMDUV(short uvx, short uvy) {
        this.uvx = uvx;
        this.uvy = uvy;
    }
    
    int i = 0;
    
    public void render() {
        glTexCoord2f((uvx) / TMDViewer.IMAGE_SIZE_X, (uvy) / TMDViewer.IMAGE_SIZE_Y);
    }
    
    public short getU() {
        return uvx;
    }
    
    public short getW() {
        return uvy;
    }
    
    @Override
    public String toString() {
        return uvx + " " + uvy;
    }
}
