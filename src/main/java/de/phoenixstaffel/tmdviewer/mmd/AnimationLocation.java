package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.GameFile;

public class AnimationLocation {
    private short rotX;
    private short rotY;
    private short rotZ;
    private short locX;
    private short locY;
    private short locZ;
    
    public AnimationLocation(GameFile parent) throws IOException {
        rotX = parent.readShort();
        rotY = parent.readShort();
        rotZ = parent.readShort();
        locX = parent.readShort();
        locY = parent.readShort();
        locZ = parent.readShort();
    }
    
    @Override
    public String toString() {
        return rotX + " " + rotY + " " + rotZ + " " + locX + " "+ locY + " " + locZ;
    }
}