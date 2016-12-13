package de.phoenixstaffel.tmdviewer.map;

import java.io.IOException;

public class MAPDigimon {
    
    private short type;
    
    private short unknown1;
    
    private short positionX;
    private short positionY;
    private short positionZ;
    
    private short rotationX;
    private short rotationY;
    private short rotationZ;
    
    private short aiTrackingRange;
    
    private short unknown2;
    
    private byte scriptPointer;
    private byte unknown3;
    
    private short maxHP1;
    private short maxMP1;
    private short maxHP2;
    private short maxMP2;
    
    private short offense;
    private short defense;
    private short speed;
    private short brains;
    
    private short bits;
    
    private short unknown4;
    private short unknown5;
    
    private short move1;
    private short move2;
    private short move3;
    private short move4;
    
    private short move1Chance;
    private short move2Chance;
    private short move3Chance;
    private short move4Chance;
    
    private short unknown10;
    private short unknown11;
    private short unknown12;
    
    private short numberAISections;
    
    private short[] aiSection = new short[8];
    
    private short[][] aiSectionPos;
    
    public MAPDigimon(MAPFile file) throws IOException {
        // TODO
        type = file.readShort();
        
        unknown1 = file.readShort();
        
        positionX = file.readShort();
        positionY = file.readShort();
        positionZ = file.readShort();
        
        rotationX = file.readShort();
        rotationY = file.readShort();
        rotationZ = file.readShort();
        
        aiTrackingRange = file.readShort();
        
        unknown2 = file.readShort();
        
        scriptPointer = file.readByte();
        unknown3 = file.readByte();
        
        maxHP1 = file.readShort();
        maxMP1 = file.readShort();
        maxHP2 = file.readShort();
        maxMP2 = file.readShort();
        
        offense = file.readShort();
        defense = file.readShort();
        speed = file.readShort();
        brains = file.readShort();
        
        bits = file.readShort();
        
        unknown4 = file.readShort();
        unknown5 = file.readShort();
        
        move1 = file.readShort();
        move2 = file.readShort();
        move3 = file.readShort();
        move4 = file.readShort();
        
        move1Chance = file.readShort();
        move2Chance = file.readShort();
        move3Chance = file.readShort();
        move4Chance = file.readShort();
        
        unknown10 = file.readShort();
        unknown11 = file.readShort();
        unknown12 = file.readShort();
        
        numberAISections = file.readShort();
        
        for(int i = 0; i < 8; i++)
            aiSection[i] = file.readShort();
        
        aiSectionPos = new short[numberAISections][3];
        
        for(int i = 0; i < numberAISections; i++)
        {
            aiSectionPos[i][0] = file.readShort();
            aiSectionPos[i][1] = file.readShort();
            aiSectionPos[i][2] = file.readShort();
        }
    }

    public short getType() {
        return type;
    }
    
    public String asCSV() {
        StringBuilder sb = new StringBuilder();
        
        sb.append(type + ",");
        sb.append(unknown1 + ",");
        sb.append(positionX + ",");
        sb.append(positionY + ",");
        sb.append(positionZ + ",");
        sb.append(rotationX + ",");
        sb.append(rotationY + ",");
        sb.append(rotationZ + ",");
        sb.append(aiTrackingRange + ",");
        sb.append(unknown2 + ",");
        sb.append(scriptPointer + ",");
        sb.append(unknown3 + ",");

        sb.append(maxHP1 + ",");
        sb.append(maxMP1 + ",");
        sb.append(maxHP2 + ",");
        sb.append(maxMP2 + ",");
        sb.append(offense + ",");
        sb.append(defense + ",");
        sb.append(speed + ",");
        sb.append(brains + ",");
        
        sb.append(bits + ",");
        sb.append(unknown4 + ",");
        sb.append(unknown5 + ",");
        

        sb.append(move1 + ",");
        sb.append(move2 + ",");
        sb.append(move3 + ",");
        sb.append(move4 + ",");

        sb.append(move1Chance + ",");
        sb.append(move2Chance + ",");
        sb.append(move3Chance + ",");
        sb.append(move4Chance + ",");
        sb.append(unknown10+ ",");
        sb.append(unknown11+ ",");
        sb.append(unknown12+ ",");

        sb.append(numberAISections);
        
        return sb.toString();
    }
}
