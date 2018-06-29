package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Checks whether a given PStat is not equal a given value.
 */
public class NotEqualsInstruction implements IfOperation {
    private byte pstat;
    private byte value;
    
    public NotEqualsInstruction(SCNFile file) throws IOException {
        pstat = file.readByte();
        value = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "pstat(" + Byte.toUnsignedInt(pstat) + ") != " + value;
    }
}
