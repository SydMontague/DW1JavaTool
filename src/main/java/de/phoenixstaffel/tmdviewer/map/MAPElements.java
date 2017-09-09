package de.phoenixstaffel.tmdviewer.map;

import java.io.IOException;

public class MAPElements {
    
    private short[] spawnX = new short[10];
    private short[] spawnZ = new short[10];
    private short[] spawnY = new short[10];
    private short[] rotation = new short[10];
    
    private short[] warpTargetMap = new short[10];
    private short[] warpTargetPoint = new short[10];
    
    private short numberDigimon;
    private MAPDigimon[] digimon = new MAPDigimon[0];
    
    public MAPElements(MAPFile file) throws IOException {
        for (int i = 0; i < 10; i++)
            spawnX[i] = file.readShort();
        for (int i = 0; i < 10; i++)
            spawnZ[i] = file.readShort();
        for (int i = 0; i < 10; i++)
            spawnY[i] = file.readShort();
        for (int i = 0; i < 10; i++)
            rotation[i] = file.readShort();
        for (int i = 0; i < 10; i++)
            warpTargetMap[i] = file.readShort();
        for (int i = 0; i < 10; i++)
            warpTargetPoint[i] = file.readShort();
        
        numberDigimon = file.readShort();
        
        if (numberDigimon <= 8 && numberDigimon >= 0) {
            digimon = new MAPDigimon[numberDigimon];
            
            for (int i = 0; i < digimon.length; i++) {
                digimon[i] = new MAPDigimon(file);
            }
        }
        else
            System.out.println(file.getName() + " is malformatted, as it claims to contain more than 8 Digimon.");
        
    }
    
    public MAPDigimon[] getDigimon() {
        return digimon;
    }
    
    public short[] getWarpTargetMap() {
        return warpTargetMap;
    }
}
