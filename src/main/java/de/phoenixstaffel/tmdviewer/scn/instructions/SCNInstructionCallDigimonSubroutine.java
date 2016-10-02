package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/*
 * 00 - go poop
 * 02 - triggers "evolve back" from Sukamon
 * 0A - triggers evolution based on pstat FE
 *
 * D6 - training animation?
 */
@SuppressWarnings("unused")
public class SCNInstructionCallDigimonSubroutine implements SCNInstruction {
    private static final byte FIRST = 0x49;

    private byte routine; // TODO map routines

    public SCNInstructionCallDigimonSubroutine(SCNFile file) throws IOException {
        routine = file.readByte();
    }
    
    @Override
    public String getCode() {
        return "callDigimonRoutine " + routine;
    }
}
