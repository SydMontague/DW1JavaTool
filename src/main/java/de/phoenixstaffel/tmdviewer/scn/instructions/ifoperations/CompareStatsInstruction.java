package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;
import de.phoenixstaffel.tmdviewer.scn.instructions.ModifyStats;

/**
 * Compares a given stat with a given value. See {@link:ModifyStats}.
 */
public class CompareStatsInstruction implements IfOperation {
    private ModifyStats stat;
    private Comperator comperator;
    private short value;
    
    public CompareStatsInstruction(SCNFile file) throws IOException {
        stat = ModifyStats.get(file.readByte());
        comperator = Comperator.get(file.readByte());
        value = file.readShort();
    }
    
    @Override
    public String getCode() {
        return stat + " " + comperator.getSign() + " " + value;
    }
}
