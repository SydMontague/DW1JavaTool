package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Only limited useful, inventory size gets reset everytime you open the inventory.
 */
@SuppressWarnings("unused")
public class SCNInstructionSetInventorySize implements SCNInstruction {
    private static final byte FIRST = 0x23;

    private byte size;

    public SCNInstructionSetInventorySize(SCNFile file) throws IOException {
        size = file.readByte();
    }

    @Override
    public String getCode() {
        return "setInventorySize " + size;
    }
}
