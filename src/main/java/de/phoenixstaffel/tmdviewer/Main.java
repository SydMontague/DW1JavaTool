package de.phoenixstaffel.tmdviewer;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.stream.FileImageOutputStream;
import javax.imageio.stream.ImageOutputStream;

import de.phoenixstaffel.tmdviewer.dependencies.GifSequenceWriter;
import de.phoenixstaffel.tmdviewer.map.MAPFile;
import de.phoenixstaffel.tmdviewer.tim.TIMFile;

public class Main {
    
    private static int SIZE_X = 16;
    private static int SIZE_Y = 16;
    
    
    //TODO read these files from the ROM and modify it
    //TODO check YAKA22.MAP why it is malformatted
    public static void main(String[] args) throws IOException {
        
        //new SCNFile(new File("OriginalFiles/SCN/DG.SCN"), 223);
        //new SCNFile(new File("OriginalFiles/SCN/MAPHEAD.SCN"), 1);       
        
        //new TIMFile(FileChannel.open(new File("OriginalFiles/ETCHI/EFEDAT.EFE").toPath()).position(0x104C), "lol").save(new File("OutputFiles/Test.PNG"), 0);
        //new MMDFile(new File("models/GABU.MMD"));
        //new SCNFile(new File("OriginalFiles/SCN/GARBAGE.SCN"));
        
        //new SCNFile(new File("OriginalFiles/SCN/MAPHEAD.SCN"));
            /*for (File f : new File("OriginalFiles/MAP").listFiles())
                for (File f2 : f.listFiles((a, b) -> b.endsWith(".MAP"))) {
                    try {
                        new MAPFile(f2);//.saveImage(new File("OutputFiles/MapBackgrounds/" + f2.getName() + "/"));
                    }
                    catch (Exception e) {
                        System.out.println("Exception while reading " + f2.getName());
                    }
                }*/
        
        //new MAPFile(new File("OriginalFiles\\MAP\\MAP3\\GCAN05.MAP"));//.savee(new File("OutputFiles/"));//.saveImage(new File("OutputFiles/Test.PNG"));
        new MAPFile(new File("OriginalFiles\\MAP\\MAP1\\MAYO06.MAP"));//.savee(new File("OutputFiles/"));//.saveImage(new File("OutputFiles/Test.PNG"));
        //new TFSFile(new File("OriginalFiles\\MAP\\MAP1\\MAYO01.TFS"));//.saveImage(new File("OutputFiles/Test.PNG"));
        //new TFSFile(new File("OriginalFiles\\MAP\\MAP1\\MAYO01.TFS")).saveImage(new File("OutputFiles/Test.PNG"));
        //new TFSFile(new File("OriginalFiles\\MAP\\MAP11\\GOMI01.TFS")).saveImage(new File("OutputFiles/Test.PNG"));
    }
    
    
    public static void generateGifs(TIMFile image) throws IOException {
        for (int palette = 0; palette < image.getPaletteCount() && palette < 7; palette++) {
            BufferedImage buffImage = image.getBufferedImage(palette);
            
            for (int x = 0; x < image.getHeight() / (SIZE_X * 2); x++)
                for (int y = 0; y < image.getWidth() / (SIZE_Y * 2); y++) {
                    
                    ImageOutputStream str = new FileImageOutputStream(new File("output/gifs/" + image.getName() + "_" + x + "_" + y + "_" + palette + ".gif"));
                    
                    GifSequenceWriter writer = new GifSequenceWriter(str, buffImage.getType(), 500, true);
                    
                    for (int i = 0; i < 2; i++)
                        for (int j = 0; j < 2; j++) {
                            writer.writeToSequence(buffImage.getSubimage(x * SIZE_X * 2, y * SIZE_Y * 2, SIZE_X, SIZE_Y));
                            writer.writeToSequence(buffImage.getSubimage(x * SIZE_X * 2 + SIZE_X, y * SIZE_Y * 2, SIZE_X, SIZE_Y));
                            // writer.writeToSequence(buffImage.getSubimage(x * SIZE_X * 2, y * SIZE_Y * 2 + SIZE_Y, SIZE_X, SIZE_Y));
                            // writer.writeToSequence(buffImage.getSubimage(x * SIZE_X * 2 + SIZE_Y, y * SIZE_Y * 2 + SIZE_Y, SIZE_X, SIZE_Y));
                        }
                    
                    writer.close();
                    str.close();
                }
        }
    }
}
