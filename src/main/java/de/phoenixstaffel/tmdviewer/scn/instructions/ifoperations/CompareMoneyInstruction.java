package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Compares the player's money with a given value
 */
public class CompareMoneyInstruction implements IfOperation {
    private Comperator comperator;
    private int value;
    
    public CompareMoneyInstruction(SCNFile file) throws IOException {
        file.readByte();
        comperator = Comperator.get(file.readByte());
        value = file.readInt();
    }
    
    @Override
    public String getCode() {
        return "getMoney " + comperator.getSign() + " " + value;
    }
}
