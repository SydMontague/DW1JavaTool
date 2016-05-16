package de.phoenixstaffel.tmdviewer.map;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import de.phoenixstaffel.tmdviewer.GameFile;
import de.phoenixstaffel.tmdviewer.tim.TIMFile;

public class MAPFile extends GameFile {
    private static final int TILE_SIZE = 50;
    
    // points to the first entry of whatever is in the MAP files (probably images?),
    // gets used to detect the tileDefinitionPointer, which is exactly 4 bytes before this.
    private List<Integer> header = new ArrayList<>();
    
    private List<TIMFile> images = new ArrayList<>();
    
    private MAPSetup setup;
    private MAPObjects dunnoObjects;
    private MAPElements elements;
    
    //TileMap - used for collision and tile based scripting (e.g. warp zones)
    private byte[][] tiles = new byte[100][100];
    
    public MAPFile(File file) throws IOException {
        super(file);
        
        header.add(readInt());
        
        while (getChannel().position() < header.get(0))
            header.add(readInt());

        // first section (camera, light and more)
        setup = new MAPSetup(this);
        
        // image sections
        for (int i = 1; i < header.size() - 3; i++)
            images.add(new TIMFile(getChannel(), getName() + i));
        
        // 3rd last section
        if(header.size() > 3)
            dunnoObjects = new MAPObjects(this);

        // 2nd last section (warp targets and digimon)   
        elements = new MAPElements(this);
        
        // last section (collisions)
        for (int x = 0; x < 100; x++)
            for (int y = 0; y < 100; y++)
                tiles[x][y] = readByte();
    }
    
    
    public void saveTileMap(File file) {
        BufferedImage image = new BufferedImage(TILE_SIZE * 100, TILE_SIZE * 100, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        
        for (int x = 0; x < 100; x++)
            for (int y = 0; y < 100; y++) {
                byte value = tiles[y][x];
                
                if (value == -128)
                    g.setColor(Color.BLACK);
                else if (value == 0x00)
                    g.setColor(Color.WHITE);
                else {
                    int val = 0;
                    val += (((value & 0b01000000) << 1) << 16);
                    val += (((value & 0b00111000) << 2) << 8);
                    val += ((value & 0b00000111) << 5);
                    g.setColor(new Color(val));
                    
                }
                
                g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE * 2);
            }
        
        try {
            ImageIO.write(image, "PNG", file);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void saveMapTIMs(File file) {
        if (!file.exists())
            file.mkdir();
        
        for (TIMFile i : images) {
            for (int a = 0; a < i.getPaletteCount(); a++)
                i.save(new File(file, i.getName() + "." + a + ".png"), a);
        }
    }

    public MAPElements getElements() {
        return elements;
    }

    public MAPObjects getDunnoObjects() {
        return dunnoObjects;
    }

    public MAPSetup getSetup() {
        return setup;
    }
}
