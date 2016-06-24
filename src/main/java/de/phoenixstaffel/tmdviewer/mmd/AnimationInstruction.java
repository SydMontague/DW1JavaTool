package de.phoenixstaffel.tmdviewer.mmd;

import java.io.IOException;
import java.util.List;

public abstract class AnimationInstruction {
    protected byte object;
    protected byte action;
    
    protected short[] values;
    
    protected AnimationInstruction(MMDFile file, short val) throws IOException {
        object = (byte) (val & 0xFF);
        action = (byte) ((val & 0xFF00) >> 8);
    }
    
    public void print() {
        System.out.print(String.format("%02X ", object));
        System.out.print(String.format("%02X ", action));
        
        for (short s : values)
            System.out.print(String.format("%04X ", s));
        
        System.out.println();
    }
    
    public static AnimationInstruction craft(MMDFile file) throws IOException {
        short first = file.readShort();
        
        if (first == 0)
            return new AnimationInstructionEnd(file, first);
        
        switch ((Short.toUnsignedInt(first) & 0xFF00)) {
            case 0x8000:
                return new AnimationInstruction80(file, first);
            case 0x8100:
                return new AnimationInstruction81(file, first);
            case 0x8200:
                return new AnimationInstruction82(file, first);
            case 0x8400:
                return new AnimationInstruction84(file, first);
            case 0x8600:
                return new AnimationInstruction86(file, first);
            case 0x8800:
                return new AnimationInstruction88(file, first);
            case 0x8900:
                return new AnimationInstruction89(file, first);
            case 0x8A00:
                return new AnimationInstruction8A(file, first);
            case 0x8C00:
                return new AnimationInstruction8C(file, first);
            case 0x8E00:
                return new AnimationInstruction8E(file, first);
            case 0x9000:
                return new AnimationInstruction90(file, first);
            case 0x4000:
                return new AnimationInstruction40(file, first);
            case 0x3000:
                return new AnimationInstruction30(file, first);
            case 0x2000:
                return new AnimationInstruction20(file, first);
            case 0x1000:
                return new AnimationInstruction10(file, first);
            case 0x0000:
                return new AnimationInstruction00(file, first);
            default:
                System.out.println("Unknown: " + Integer.toHexString(first));
        }
        
        return new AnimationInstruction00(file, first);
    }
}
