package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Compares a value indexed by it's card ID with another value.
 */
public class CompareCardsInstruction implements IfOperation {
    private byte card;
    private Comperator comperator;
    private short value;
    
    public CompareCardsInstruction(SCNFile file) throws IOException {
        card = file.readByte();
        comperator = Comperator.get(file.readByte());
        value = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "card(" + card + ") " + comperator.getSign() + " " + value;
    }
}
