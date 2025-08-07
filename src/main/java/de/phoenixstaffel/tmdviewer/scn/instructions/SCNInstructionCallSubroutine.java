package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

/*
 * 0 Kunemon
 * 1 ShogunGekomon
 * 2 Mojyamon1
 * 6 start D cup
 * 8 "don't have anything to sell"
 * 9 Giromon's Jukebox
 * A Birdra Transport
 * B Item Bank
 * E Buy single card
 * F Display bits
 * 
 * 0x20 based on pstat 254, 2 -> rename Tamer, 3 -> rename Digimon, everything else -> start initial dialogue (renames both, does nothing else?)
 * 
 * 0x2D white fadeout
 * 0x2E bright flash
 * 0x2F "Moves not passed on"
 * 0x30 Save machine
 */
@SuppressWarnings("unused")
public class SCNInstructionCallSubroutine implements SCNInstruction {
    private static final byte FIRST = 0x64;

    private byte routine; // TODO map routines

    public SCNInstructionCallSubroutine(SCNFile file) throws IOException {
        routine = file.readByte();
    }
    
    @Override
    public String getCode() {
        // TODO Auto-generated method stub
        return "callRoutine " + routine;
    }

}
