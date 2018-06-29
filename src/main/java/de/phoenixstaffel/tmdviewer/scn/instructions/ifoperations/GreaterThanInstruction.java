package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Checks whether a given PStat greater than a given value.
 */
public class GreaterThanInstruction implements IfOperation {
    private byte pstat;
    private byte value;
    
    public GreaterThanInstruction(SCNFile file) throws IOException {
        pstat = file.readByte();
        value = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "pstat(" + Byte.toUnsignedInt(pstat) + ") > " + value;
    }
}
