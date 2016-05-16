package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionUnknownFF implements SCNInstruction {
    private static final byte FIRST = (byte) 0xFF;
    private byte empty;
    
    
    private List<Short> garbage = new ArrayList<>();
    
    public SCNInstructionUnknownFF(SCNFile file, long end) throws IOException {
        empty = file.readByte();

        while (file.getChannel().position() < end) {
            short section = file.readShort();
            garbage.add(section);
            if(section == -1)
                break;

        }
    }
}
