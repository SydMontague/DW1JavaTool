package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Checks whether the player has learned a certain move.
 */
public class HasTechInstruction implements IfOperation {
    private byte move;
    private byte value;
    
    public HasTechInstruction(SCNFile file) throws IOException {
        move = file.readByte();
        value = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "move(" + move + ") == " + value;
    }
}
