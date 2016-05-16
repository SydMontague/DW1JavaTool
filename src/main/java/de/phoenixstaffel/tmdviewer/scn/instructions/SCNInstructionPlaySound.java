package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.Utils;
import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionPlaySound implements SCNInstruction {
    private static final byte FIRST = 0x5A;
    private byte empty; //unused
    
    //TODO map all sounds
    private short soundId;
    
    
    private List<Short> chars = new ArrayList<>();
    
    public SCNInstructionPlaySound(SCNFile file) throws IOException {
        empty = file.readByte();
        soundId = file.readShort();
    }
}
