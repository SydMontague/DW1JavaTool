package de.phoenixstaffel.tmdviewer.scn;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import de.phoenixstaffel.tmdviewer.scn.instructions.SCNInstruction;

public class SCNScript {
    private short headerSize;
    private Map<Short, SCNSection> sectionMap = new HashMap<>();
    
    public SCNScript(SCNFile file) throws IOException {
        this(file, file.getChannel().size());
    }
    
    public SCNScript(SCNFile file, long end) throws IOException {
        long start = file.getChannel().position();
        headerSize = file.readShort();
        
        Map<Short, Short> pointerMap = new HashMap<>();
        while (true) {
            short section = file.readShort();
            
            if (section == -1)
                break;
            
            pointerMap.put(section, file.readShort());
        }
        
        while(file.getChannel().position() < end)
        {
            SCNInstruction.craft(file.readByte(), file, end);
        }
        /*
        for (Entry<Short, Short> entry : pointerMap.entrySet()) {
            file.getChannel().position(entry.getValue() + start);
            sectionMap.put(entry.getKey(), new SCNSection(file, end));
        }*/
    }
}
