package de.phoenixstaffel.tmdviewer.scn;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import de.phoenixstaffel.tmdviewer.scn.instructions.SCNInstruction;

public class SCNScript {
    private short headerSize;
    private long start;
    private Map<Short, Short> pointerMap = new HashMap<>();
    
    private Map<Long, SCNInstruction> instructionList = new TreeMap<>();
    
    public SCNScript(SCNFile file) throws IOException {
        this(file, file.getChannel().size());
    }
    
    public SCNScript(SCNFile file, long end) throws IOException {
        start = file.getChannel().position();
        headerSize = file.readShort();
        
        while (true) {
            short section = file.readShort();
            
            if (section == -1)
                break;
            
            pointerMap.put(section, file.readShort());
            
        }
        
        while (file.getChannel().position() < end) {
            long lstart = file.getChannel().position() - start;
            byte b = file.readByte();
            
            SCNInstruction i = SCNInstruction.craft(b, file, end);
            if(b == SCNInstruction.Instruction.GARBAGE.getValue())
                return;
            instructionList.put(lstart, i);
        }
    }
    
    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        DecimalFormat f = new DecimalFormat("000000 ");
        
        for (Entry<Long, SCNInstruction> instr : instructionList.entrySet()) {
            if (pointerMap.containsValue(instr.getKey().shortValue())) {
                b.append("Section_");
                b.append(pointerMap.entrySet().stream().filter(a -> a.getValue() == instr.getKey().shortValue())
                                   .map(a -> a.getKey()).findFirst().orElseGet(() -> (short) 0));
                b.append(":\n");
            }
            b.append(f.format(instr.getKey())).append(instr.getValue().getCode()).append("\n");
            
        }
        
        return b.toString();
    }
    
    public long getStart() {
        return start;
    }
}
