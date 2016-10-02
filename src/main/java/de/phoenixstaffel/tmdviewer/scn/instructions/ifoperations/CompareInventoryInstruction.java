package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Compares the amount of a given item in the players inventory with a given value.
 */
public class CompareInventoryInstruction implements IfOperation {
    private byte item;
    private Comperator comperator;
    private short amount;
    
    public CompareInventoryInstruction(SCNFile file) throws IOException {
        item = file.readByte();
        comperator = Comperator.get(file.readByte());
        amount = file.readShort();
    }
    
    @Override
    public String getCode() {
        return "item(" + item + ") " + comperator.getSign() + " " + amount;
    }
}
