package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/**
 * Executes an AND operation on the condition byte with a given mask and compares the result with a given value.
 * 1 - Sleep
 * 2 - Tired
 * 4 - Hunger
 * 8 - Poop
 * 16 - Unhappy / Butterfly
 * 32 - Injured
 * 64 - Sick
 */
public class ConditionEqualsInstruction implements IfOperation {
    private byte mask;
    private byte value;
    
    public ConditionEqualsInstruction(SCNFile file) throws IOException {
        mask = file.readByte();
        value = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "condition(" + mask + ") == " + value;
    }
}
