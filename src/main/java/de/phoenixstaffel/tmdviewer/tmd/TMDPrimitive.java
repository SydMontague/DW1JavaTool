package de.phoenixstaffel.tmdviewer.tmd;

import java.io.IOException;

public class TMDPrimitive {
    private final TMDObject obj;
    
    private byte olen;
    private byte ilen;
    private byte flag;
    private byte mode;
    
    private TMDPrimitivePacket content;
    
    public TMDPrimitive(TMDFile parent, TMDObject obj) throws IOException {
        this.obj = obj;
        olen = parent.readByte();
        ilen = parent.readByte();
        flag = parent.readByte();
        mode = parent.readByte();
        
        content = craftPacket(parent);
    }
    
    @Override
    public String toString() {
        return "olen: " + olen + " ilen " + ilen + " flag " + flag + " mode " + mode;
    }
    
    public byte getMode() {
        return mode;
    }
    
    public byte getFlag() {
        return flag;
    }
    
    public void render() {
        content.render();
    }
    
    public TMDObject getObj() {
        return obj;
    }
    
    private TMDPrimitivePacket craftPacket(TMDFile parent) throws IOException {
        return new TMDPrimitivePacket(parent, this);
    }
    
    public byte getIlen() {
        return ilen;
    }
    
    public int getSize() {
        return ilen * 4 + 4;
    }

    public TMDPrimitivePacket getPacket() {
        return content;
    }
}
