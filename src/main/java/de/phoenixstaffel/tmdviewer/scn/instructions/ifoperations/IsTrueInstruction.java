package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Checks whether a given trigger is true.
 */
public class IsTrueInstruction implements IfOperation {
    private short triggerId;
    
    public IsTrueInstruction(SCNFile file) throws IOException {
        triggerId = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "trigger(" + Short.toUnsignedInt(triggerId) + ") == true";
    }
}
