package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionPlaySound implements SCNInstruction {
    private static final byte FIRST = 0x5A;
    private byte empty; // unused

    private byte soundRegister;
    private byte soundId; // TODO map all sounds

    public SCNInstructionPlaySound(SCNFile file) throws IOException {
        empty = file.readByte();
        soundRegister = file.readByte();
        soundId = file.readByte();
    }

    @Override
    public String getCode() {
        return "playSound " + soundRegister + " " + soundId;
    }
}
