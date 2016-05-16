package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionDealMapDamage implements SCNInstruction {
    private static final byte FIRST = 0x69;
    
    private byte amountModifier; //TODO map
    /*
     * 0 - 3% max
     * 1 - 100% max
     * 2 - 14% max
     * 3 - 0% max
     * 4 - 23% max
     * 5 - 56% max
     */
    
    
    public SCNInstructionDealMapDamage(SCNFile file) throws IOException {
        amountModifier = file.readByte();
    }
}
