package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionSetRectImpassible implements SCNInstruction {
    private static final byte FIRST = 0x7C;
    private byte empty;
    
    private short x;
    private short y;
    private byte width;
    private byte height;
    
    public SCNInstructionSetRectImpassible(SCNFile file) throws IOException {
        empty = file.readByte();
        x = file.readShort();
        y = file.readShort();
        width = file.readByte();
        height = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "setRectImpassible " + empty + " " + x + " " + y + " " + width + " " + height;
    }
}
