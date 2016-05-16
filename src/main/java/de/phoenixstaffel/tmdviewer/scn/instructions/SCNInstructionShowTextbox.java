package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.Utils;
import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionShowTextbox implements SCNInstruction {
    private static final byte FIRST = 0x1A;
    private byte empty;
    
    
    private List<Short> chars = new ArrayList<>();
    
    public SCNInstructionShowTextbox(SCNFile file, long end) throws IOException {
        empty = file.readByte();
        
        StringBuilder builder = new StringBuilder();
        
        String letter;
        do {
            short value = file.readShort();
            chars.add(value);
            letter = Utils.getGameCharacter(value);
            builder.append(letter);
            
        } while(!letter.equals("") && file.getChannel().position() < end);
        
        //System.out.println(builder.toString());
    }
}
