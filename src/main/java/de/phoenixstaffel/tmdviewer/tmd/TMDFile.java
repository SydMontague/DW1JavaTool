package de.phoenixstaffel.tmdviewer.tmd;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.GameFile;

public class TMDFile extends GameFile {
    public static final int TMD_HEADER_SIZE = 12;
    
    private int offset;
    
    private int id;
    private int flags; // TODO unimplemented
    private int numObj;
    
    private List<TMDObject> objects = new ArrayList<>();
    
    public TMDFile(FileChannel chan) throws IOException {
        super(chan);
        offset = (int) getChannel().position();
        load();
    }
    
    public TMDFile(File file) throws IOException {
        super(file);
        offset = 0;
        load();
    }
    
    private void load() throws IOException {
        id = readInt();
        
        if (id != 0x00000041)
            throw new IllegalArgumentException("The given file/channel does not point to a TMD File");
        
        flags = readInt();
        numObj = readInt();
        
        long objStart = getChannel().position();
        
        for (int i = 0; i < numObj; i++) {
            long start = objStart + TMDObject.SIZE * i;
            objects.add(new TMDObject(this, start));
        }
    }
    
    public int getFormatVersion() {
        return id;
    }
    
    public int getOffset() {
        return offset;
    }
    
    public int getSize() {
        int size = TMD_HEADER_SIZE;
        for (TMDObject obj : objects)
            size += obj.getSize();
        
        return size;
    }
    
    public void render() {
        for (TMDObject tmdObject : objects) {
            tmdObject.render();
        }
        
    }

    public int getObjectCount() {
        return numObj;
    }
    
    public String toObj() {
        StringBuilder builder = new StringBuilder();
        
        int i = 0;
        for(TMDObject o : objects) {
            builder.append("o object_" + i++).append("\n");
            builder.append(o.toObj());
        }
        
        
        return builder.toString();
    }
}
