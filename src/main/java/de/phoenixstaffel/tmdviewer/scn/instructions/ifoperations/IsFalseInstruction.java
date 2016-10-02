package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Checks whether a given trigger is false.
 */
public class IsFalseInstruction implements IfOperation {
    private short pstat;
    
    public IsFalseInstruction(SCNFile file) throws IOException {
        pstat = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "trigger(" + pstat + ") == false";
    }
}
