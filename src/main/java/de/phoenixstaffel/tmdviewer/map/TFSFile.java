package de.phoenixstaffel.tmdviewer.map;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import de.phoenixstaffel.tmdviewer.GameFile;
import de.phoenixstaffel.tmdviewer.tim.TIMColor;

public class TFSFile extends GameFile {
    private final short width;
    private final short height;
    private final short paletteCount;
    private final short padding;
    
    private List<TFSImage> images = new ArrayList<>();
    
    private TIMColor[][] colors;
    
    public TFSFile(File file) throws IOException {
        super(file, file.getName());
        
        width = readShort();
        height = readShort();
        paletteCount = readShort();
        padding = readShort();
        
        colors = new TIMColor[paletteCount][256];
        
        for (int j = 0; j < paletteCount; j++)
            for (int i = 0; i < 256; i++)
                colors[j][i] = new TIMColor(readShort());
        
        while (getChannel().position() < getChannel().size())
            images.add(new TFSImage(this));
    }
    
    public void saveImage(File file) {
        if (!file.exists())
            file.mkdir();
        
        short maxY = (short) (images.stream().max((a, b) -> a.getPositionX() > b.getPositionX() ? 1 : -1).get().getPositionX() + 128);
        short maxX = (short) (images.stream().max((a, b) -> a.getPositionY() > b.getPositionY() ? 1 : -1).get().getPositionY() * 2 + 128);
        
        BufferedImage image = new BufferedImage(maxX, maxY, BufferedImage.TYPE_4BYTE_ABGR);
        
        for (int id = 0; id < colors.length; id++) {
            for (TFSImage i : images)
                for (int x = 0; x < 128; x++)
                    for (int y = 0; y < 128; y++)
                        image.setRGB(x + i.getPositionY() * 2, y + i.getPositionX(), colors[id][Byte.toUnsignedInt(i.getPixel(x, y))].asARBG());
            
            try {
                ImageIO.write(image, "PNG", new File(file, getName() + "." + id + ".PNG"));
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void saveImageWrong(File file) {
        BufferedImage image = new BufferedImage(width * 128, height * 128, BufferedImage.TYPE_4BYTE_ABGR);
        
        int imageCount = 0;
        for (int id = 0; id < colors.length; id++) {
            for (TFSImage i : images) {
                for (int x = 0; x < 128; x++)
                    for (int y = 0; y < 128; y++) {
                        image.setRGB(x + 128 * (imageCount % width), y + 128 * (imageCount / width), colors[id][Byte.toUnsignedInt(i.getPixel(x, y))].asARBG());
                        
                    }
                imageCount++;
            }
            try {
                ImageIO.write(image, "PNG", new File(file, getName() + "." + id + ".PNG"));
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public short getPaletteCount() {
        return paletteCount;
    }
    
    public short getWidth() {
        return width;
    }
    
    public short getHeight() {
        return height;
    }
    
    public short getPadding() {
        return padding;
    }
}
