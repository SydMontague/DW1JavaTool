package de.phoenixstaffel.tmdviewer.map;

import java.io.IOException;

public class TFSImage {
    private final short positionX;
    private final short positionY;
    private final byte[][] data = new byte[128][128];
    
    public TFSImage(TFSFile image) throws IOException {
        positionY = image.readShort();
        positionX = image.readShort();
        
        for (int y = 0; y < 64; y++)
            for (int i = 0; i < 128; i++)
                data[i][y] = image.readByte();
        
        for (int y = 0; y < 64; y++)
            for (int i = 0; i < 128; i++)
                data[i][y + 64] = image.readByte();
    }

    public short getPositionY() {
        return positionY;
    }

    public short getPositionX() {
        return positionX;
    }

    public byte getPixel(int x, int y) {
        return data[x][y];
    }
}