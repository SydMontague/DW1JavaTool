package de.phoenixstaffel.tmdviewer.scn;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.scn.instructions.SCNInstruction;
import de.phoenixstaffel.tmdviewer.scn.instructions.SCNInstructionEndSection;

public class SCNSection {
    private List<SCNInstruction> instructions = new ArrayList<>();
    
    public SCNSection(SCNFile file, long end) throws IOException {
        while (true) {
            SCNInstruction instruction = SCNInstruction.craft(file.readByte(), file, end);
            instructions.add(instruction);
            
            if(instruction instanceof SCNInstructionEndSection)
                break;
        }
    }
    
    public List<SCNInstruction> getInstructions() {
        return instructions;
    }
}