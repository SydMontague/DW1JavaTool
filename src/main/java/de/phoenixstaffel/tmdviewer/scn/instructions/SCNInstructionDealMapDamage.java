package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Deals damage to the Digimon according to the value set into the given pstat
 */
@SuppressWarnings("unused")
public class SCNInstructionDealMapDamage implements SCNInstruction {
    private static final byte FIRST = 0x69;

    private byte pstat;

    public SCNInstructionDealMapDamage(SCNFile file) throws IOException {
        pstat = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "dealDamage " + Byte.toUnsignedInt(pstat);
    }
}
