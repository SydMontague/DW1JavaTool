package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Checks whether a given PStat is greater or equal a given value.
 */
public class GreaterEqualsInstruction implements IfOperation {
    private byte pstat;
    private byte value;
    
    public GreaterEqualsInstruction(SCNFile file) throws IOException {
        pstat = file.readByte();
        value = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "pstat(" + Byte.toUnsignedInt(pstat) + ") >= " + value;
    }
}
