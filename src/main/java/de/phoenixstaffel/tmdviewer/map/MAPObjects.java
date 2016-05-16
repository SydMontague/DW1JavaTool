package de.phoenixstaffel.tmdviewer.map;

import java.io.IOException;

public class MAPObjects {
    private short objectCount;
    private MAPObject[] objectDefinitions;
    
    private short instanceCount;
    private MAPObjectInstance[] instances;
    
    public MAPObjects(MAPFile file) throws IOException {
        objectCount = file.readShort();
        
        objectDefinitions = new MAPObject[objectCount];
        
        for(int i = 0; i < objectCount; i++) {
            objectDefinitions[i] = new MAPObject(file);
        }
        
        instanceCount = file.readShort();
        instances = new MAPObjectInstance[instanceCount];
        
        for(int i = 0; i < instanceCount; i++)
            instances[i] = new MAPObjectInstance(file);
    }
}

class MAPObject {
    short unknown1; //CLUT?
    short unknown2; //CLUT?
    short width; 
    short height;
    short unknown5;
    short positionZ; //parallel to world plane
    short unknown7; //something with rotation of the objects plane? or height to world plane as well?
    short unknown8; //colors?
    short unknown9; //transparency?

    public MAPObject(MAPFile file) throws IOException {
        unknown1 = file.readShort();
        unknown2 = file.readShort();
        width = file.readShort();
        height = file.readShort();
        unknown5 = file.readShort();
        positionZ = file.readShort();
        unknown7 = file.readShort();
        unknown8 = file.readShort();
        unknown9 = file.readShort();
    }
}

class MAPObjectInstance {
    //references an object by the id used above
    short[] animationState = new short[8];
    short[] animationDuration = new short[8];

    short positionX;
    short positionY;
    short unknown1;
    
    public MAPObjectInstance(MAPFile file) throws IOException {
        for(int i = 0; i < animationState.length; i++)
            animationState[i] = file.readShort();
        
        for(int i = 0; i < animationDuration.length; i++)
            animationDuration[i] = file.readShort();
        
        positionX = file.readShort();
        positionY = file.readShort();
        unknown1 = file.readShort();
    }
}