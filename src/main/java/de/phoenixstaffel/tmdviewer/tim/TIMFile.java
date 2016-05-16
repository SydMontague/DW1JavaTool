package de.phoenixstaffel.tmdviewer.tim;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.StandardOpenOption;

import javax.imageio.ImageIO;

import org.lwjgl.BufferUtils;

import de.phoenixstaffel.tmdviewer.GameFile;

public class TIMFile extends GameFile {
    
    // TIM header
    private int magic;
    
    private boolean hasCLUT;
    private TIMType type;
    
    // Color Lookup Table (CLUT)
    private int sizeCLUT;
    
    private short paletteOrgX;
    private short paletteOrgY;
    
    private short paletteColors;
    private short numberPalettes;
    
    private TIMPalette[] palettes;
    
    // Pixel data
    private int sizePixelData;
    
    private short imageOrgX;
    private short imageOrgY;
    
    private short width;
    private short height;
    
    private byte[] imageData;
    
    public TIMFile(FileChannel channel, String name) throws IOException {
        super(channel, name);
        load();
    }
    
    public TIMFile(File file) throws IOException {
        super(file, file.getName());
        load();
    }
    
    private void load() throws IOException {
        magic = readInt();
        
        if (magic != 0x00000010)
            throw new IllegalArgumentException("The given file/channel does not point to a TIM File");
        
        int flag = readInt();
        
        hasCLUT = (flag & 0x0008) != 0;
        type = TIMType.valueOf(flag);
        
        if (hasCLUT) {
            sizeCLUT = readInt();
            paletteOrgX = readShort();
            paletteOrgY = readShort();
            paletteColors = readShort();
            numberPalettes = readShort();
            
            palettes = new TIMPalette[numberPalettes];
            
            for (int i = 0; i < numberPalettes; i++)
                palettes[i] = new TIMPalette(this);
        }
        
        sizePixelData = readInt();
        
        imageOrgX = readShort();
        imageOrgY = readShort();
        width = readShort();
        height = readShort();
        
        imageData = new byte[sizePixelData - 12];
        
        for (int i = 0; i < imageData.length; i++)
            imageData[i] = readByte();
    }
    
    public short getPaletteCount() {
        return numberPalettes;
    }
    
    public void save(File file, int palette) {
        if(file.isDirectory())
            file = new File(file, getName() + palette + ".png");
        
        BufferedImage image = new BufferedImage(width * 16 / type.getBPP(), height, BufferedImage.TYPE_INT_ARGB);
        
        for (int y = 0; y < getHeight(); y++)
            for (int x = 0; x < getWidth(); x++)
                image.setRGB(x, y, getARGBColorAt(x, y, palette));
            
        try {
            System.out.println(getName() + " " + ImageIO.write(image, "PNG", file));
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void saveAsTIM() {
        try {
            File f = new File("output/" + getName() + ".TIM");
            // if(!f.exists())
            // f.createNewFile();
            
            FileChannel writer = FileChannel.open(f.toPath(), StandardOpenOption.CREATE, StandardOpenOption.WRITE);
            ByteBuffer buff = ByteBuffer.allocate(8 * 4 + palettes.length * paletteColors * 2 + imageData.length);
            
            buff.putInt(magic);
            buff.putInt((hasCLUT ? 0x00000008 : 0x00) | type.ordinal());
            
            if (hasCLUT) {
                buff.putInt(sizeCLUT);
                buff.putShort(paletteOrgX);
                buff.putShort(paletteOrgY);
                buff.putShort(paletteColors);
                buff.putShort(numberPalettes);
                
                for (TIMPalette palette : palettes)
                    for (TIMColor color : palette.getColors())
                        buff.putShort(color.getRawValue());
            }
            
            buff.putInt(sizePixelData);
            buff.putShort(imageOrgX);
            buff.putShort(imageOrgY);
            buff.putShort(width);
            buff.putShort(height);
            buff.put(imageData);
            
            buff.flip();
            writer.write(buff);
            writer.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public int getARGBfromCLUT(int index, int paletteIndex) {
        TIMColor color = palettes[paletteIndex].getColor(index);
        
        return color.asARBG();
    }
    
    public int getARGBColorAt(int x, int y) {
        return getARGBColorAt(x, y, 0);
    }
    
    public int getARGBColorAt(int x, int y, int palette) {
        
        int index = y * getWidth() + x; // pixel index
        
        switch (type) {
            case FOUR_BIT_PALETTE:
                if (index % 2 != 0)
                    return getARGBfromCLUT((imageData[index / 2] & 0xF0) >> 4, palette);
                else
                    return getARGBfromCLUT(imageData[index / 2] & 0x0F, palette);
            case EIGHT_BIT_PALETTE:
                return getARGBfromCLUT(imageData[y * getWidth() + x], palette);
            case REAL_COLOR:
                short val = (short) ((imageData[index * 2] << 8) + imageData[index * 2 + 1]);
                return new TIMColor(val).asARBG();
            case TRUE_COLOR:
                byte red = imageData[index * 3];
                byte green = imageData[index * 3 + 1];
                byte blue = imageData[index * 3 + 2];
                return red << 16 + green << 8 + blue;

            default:
                throw new UnsupportedOperationException("The given TIM image has an unknown and unsupported type!");
        }
    }
    
    public int getWidth() {
        switch (type) {
            case FOUR_BIT_PALETTE:
                return width * 4;
            case EIGHT_BIT_PALETTE:
                return width * 2;
            default:
            case REAL_COLOR:
                return width;
            case TRUE_COLOR:
                return (int) (width / 1.5);
        }
    }
    
    public int getHeight() {
        return height;
    }
    
    public int getColorsPerPalette() {
        return paletteColors;
    }
    
    public ByteBuffer getImageData(int palette) {
        ByteBuffer buffer = BufferUtils.createByteBuffer(getWidth() * getHeight() * 4);
        
        for (int y = 0; y < getHeight(); y++)
            for (int x = 0; x < getWidth(); x++) {
                int color = getARGBColorAt(x, y, palette);
                buffer.put((byte) ((color & 0x00FF0000) >> 16));
                buffer.put((byte) ((color & 0x0000FF00) >> 8));
                buffer.put((byte) ((color & 0x000000FF) >> 0));
                buffer.put((byte) ((color & 0xFF000000) >> 24));
            }
        
        buffer.flip();
        return buffer;
    }
    
    public BufferedImage getBufferedImage(int palette) {
        BufferedImage image = new BufferedImage(width * 16 / type.getBPP(), height, BufferedImage.TYPE_INT_ARGB);
        
        for (int y = 0; y < getHeight(); y++)
            for (int x = 0; x < getWidth(); x++) {
                int color = getARGBColorAt(x, y, palette);
                
                if ((color & 0x00FFFFFF) == 0) // transparent/black
                    continue;
                
                image.setRGB(x, y, color);
            }
        
        return image;
    }
}
