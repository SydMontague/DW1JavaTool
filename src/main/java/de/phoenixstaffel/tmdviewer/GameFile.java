package de.phoenixstaffel.tmdviewer;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

import org.lwjgl.BufferUtils;

public class GameFile {
    
    private ByteBuffer byteBuf = BufferUtils.createByteBuffer(1);
    private ByteBuffer shortBuf = BufferUtils.createByteBuffer(2);
    private ByteBuffer intBuf = BufferUtils.createByteBuffer(4);
    
    private final String name;
    private FileChannel chan;
    
    public GameFile(FileChannel chan, String name) {
        this.chan = chan;
        this.name = name;
    }
    
    public GameFile(FileChannel chan) {
        this(chan, "");
    }
    
    public GameFile(File file, String name) throws IOException {
        this.name = name;
        this.chan = FileChannel.open(file.toPath());
    }
    
    public GameFile(File file) throws IOException {
        this(file, file.getName());
    }
    
    public FileChannel getChannel() {
        return chan;
    }
    
    public int readInt(long position) throws IOException {
        intBuf.clear();
        chan.read(intBuf, position);
        intBuf.flip();
        return intBuf.getInt();
    }
    
    public short readShort(long position) throws IOException {
        shortBuf.clear();
        chan.read(shortBuf, position);
        shortBuf.flip();
        return shortBuf.getShort();
    }
    
    public byte readByte(long position) throws IOException {
        byteBuf.clear();
        chan.read(byteBuf, position);
        byteBuf.flip();
        return byteBuf.get();
    }
    
    public int readInt() throws IOException {
        intBuf.clear();
        chan.read(intBuf);
        intBuf.flip();
        return intBuf.getInt();
    }
    
    public short readShort() throws IOException {
        shortBuf.clear();
        chan.read(shortBuf);
        shortBuf.flip();
        return shortBuf.getShort();
    }
    
    public byte readByte() throws IOException {
        byteBuf.clear();
        chan.read(byteBuf);
        byteBuf.flip();
        return byteBuf.get();
    }

    public String getName() {
        return name;
    }
}
