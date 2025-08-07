package de.phoenixstaffel.tmdviewer.map;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.GameFile;

public class MAPSetup {
    private final PositionInt cameraOrigin;
    private final PositionInt cameraTranslation;
    
    private final LightSource[] lights = new LightSource[3];
    
    @SuppressWarnings("unused")
    private final int unknown1;
    @SuppressWarnings("unused")
    private final int unknown2;
    @SuppressWarnings("unused")
    private final int unknown3;
    
    private final short viewerZ;
    private final short spriteScale; // ?
    
    private final int[] likeAreaTypes = new int[4];
    private final int[] dislikeAreaTypes = new int[4];
    
    private final int width;
    private final int height;
    
    private final int[] tiles; // != 0 == render it - maybe order/priority
    
    public MAPSetup(MAPFile file) throws IOException {
        cameraOrigin = new PositionInt(file);
        cameraTranslation = new PositionInt(file);
        
        lights[0] = new LightSource(file);
        lights[1] = new LightSource(file);
        lights[2] = new LightSource(file);
        
        unknown1 = file.readInt();
        unknown2 = file.readInt();
        unknown3 = file.readInt();
        
        viewerZ = file.readShort();
        spriteScale = file.readShort();
        
        for (int i = 0; i < likeAreaTypes.length; i++)
            likeAreaTypes[i] = file.readInt();
        
        for (int i = 0; i < dislikeAreaTypes.length; i++)
            dislikeAreaTypes[i] = file.readInt();
        
        width = file.readInt();
        height = file.readInt();
        
        tiles = new int[width * height];
        
        for (int i = 0; i < tiles.length; i++)
            tiles[i] = file.readInt();
    }
    
    public PositionInt getCameraOrigin() {
        return cameraOrigin;
    }
    
    public PositionInt getCameraTranslation() {
        return cameraTranslation;
    }
    
    public short getSpriteScale() {
        return spriteScale;
    }
    
    public short getViewerZ() {
        return viewerZ;
    }
    
    public int getWidth() {
        return width;
    }
    
    public int getHeight() {
        return height;
    }
    
    public int[] getTiles() {
        return tiles;
    }
    
    public int[] getLikeTypes() {
        return likeAreaTypes;
    }
    
    public int[] getDislikeTypes() {
        return dislikeAreaTypes;
    }
    
    public int getUnknown1() {
        return unknown1;
    }
    
    public int getUnknown2() {
        return unknown2;
    }
    
    public int getUnknown3() {
        return unknown3;
    }
    
    public LightSource getLight1() {
        return lights[0];
    }

    public LightSource getLight2() {
        return lights[1];
    }
    
    public LightSource getLight3() {
        return lights[2];
    }
    
    public class PositionInt {
        private final int x;
        private final int y;
        private final int z;
        
        public PositionInt(GameFile file) throws IOException {
            x = file.readInt();
            y = file.readInt();
            z = file.readInt();
        }
        
        public int getX() {
            return x;
        }
        
        public int getY() {
            return y;
        }
        
        public int getZ() {
            return z;
        }
    }
    
    public class LightSource {
        private final PositionInt position;
        
        // lightsource R/G/B seems to ignore anything but the first byte
        private final int red;
        private final int green;
        private final int blue;
        
        public LightSource(GameFile file) throws IOException {
            position = new PositionInt(file);
            
            red = file.readInt();
            green = file.readInt();
            blue = file.readInt();
        }
        
        public PositionInt getPosition() {
            return position;
        }
        
        public int getRed() {
            return red;
        }
        
        public int getGreen() {
            return green;
        }
        
        public int getBlue() {
            return blue;
        }
    }
}
