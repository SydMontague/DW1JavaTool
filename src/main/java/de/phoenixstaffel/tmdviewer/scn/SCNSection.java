package de.phoenixstaffel.tmdviewer.scn;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import de.phoenixstaffel.tmdviewer.scn.instructions.SCNInstruction;
import de.phoenixstaffel.tmdviewer.scn.instructions.SCNInstructionEndSection;

public class SCNSection {
    
    /*
     * TODO come up with a effective parsing strategy - bidirectional preferably
     * 57 00 XX XX - something with sprites?
     * 5D XX - set BGM
     * FB 00 XX XX YY YY - set script XX for map YY (assigns map id)
     * 1E 00 XX YY - set pStat XX to YY (pStat starts at 0xC159D1)
     * 25 XX - store date into pStat XX (YY DD HH MM)
     * 46 XX - load Digimon
     * 47 XX YY TT - sets model/type of Digimon YY to XX and sets autotalk flag to TT
     * 16 00 XX XX - jump to XX
     * Comperators:
     * VX XX YY ZZ
     * V - 0x8 = AND, 0x4 = OR
     * X - 0x000 = is YY true, 0x100 = is YY false, 0xA00 is YY >= ZZ, 0xD00 is YY < ZZ
     * jumpif operators
     * 11 (rng -> <=?)
     * 0A (time?)
     * 00 (bit value?)
     * 01 00 XX XX - is bit X true
     * 80 00 XX XX - is bit X false
     * Header Section
     * Size header in byte
     * XX XX YY YY - Section ID, Section Pointer
     * FF FF = end
     * Item Section
     * rand - (generates a random number between 0 and Y and stores it into X)
     * Signature: 24 00 XX YY
     * X = target address
     * Y = upper limit
     * jumpif - jumps to A when operation X on the content of Y and value of Z yields true
     * Signature: 19 00 XX XX YY ZZ 18 00 GG GG 19 00
     * X = comparison operation
     * Y = source value
     * Z = values to compare with
     * G = jump target
     * spawnItem - spawns item I at given location X Y
     * Signature: 74 II XX XX YY YY
     * I = ItemID
     * X = PositionX
     * Y = PositionY
     * spawn chest
     * Signature: 75 II UU XX 00 00 45 YY RR RR TT TT
     * I = ItemID
     * U = Unknown
     * X = PositionX
     * Y = PositionY
     * R = Rotation
     * T = Trigger ID
     * FE 00 - end section (?)
     */
    
    private short headerSize;
    private long end;
    private Map<Short, Short> sectionMap = new HashMap<>();
    
    
    public SCNSection(SCNFile file) throws IOException {
        this(file, file.getChannel().size());
    }
        
    public SCNSection(SCNFile file, long end) throws IOException {
        long start = file.getChannel().position();
        this.end = end;
        headerSize = file.readShort();
        
        int i = 0;
        while (true) {
            short section = file.readShort();

            if (section == -1)
                break;
            
            sectionMap.put(section, file.readShort());
            i++;
            //if(i > 0x468)
            //    break;
        }
        
        while (file.getChannel().position() < end) {
            //System.out.println(file.getChannel().position());
            SCNInstruction instruction = SCNInstruction.craft(file.readByte(), file, end);
            //instructions.add(instruction);
            
            //if(instruction instanceof SCNInstructionEndSection)
            //    break;
        }
        
        /*for(Entry<Short, Short> entry : sectionMap.entrySet())
        {
            file.getChannel().position(entry.getValue() + start);
            
            System.out.println("Section: " + entry.getKey() + " " + file.getChannel().position());
            new Section(file);
            
        }*/
        
    }
    
    class Section {
        
        private List<SCNInstruction> instructions = new ArrayList<>();
        
        
        public Section(SCNFile file) throws IOException {
            while (true) {
                SCNInstruction instruction = SCNInstruction.craft(file.readByte(), file, end);
                instructions.add(instruction);
                
                if(instruction instanceof SCNInstructionEndSection)
                    break;
            }
        }
    }
}
