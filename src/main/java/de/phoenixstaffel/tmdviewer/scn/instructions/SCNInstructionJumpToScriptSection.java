package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionJumpToScriptSection implements SCNInstruction {
    private static final byte FIRST = 0x17;
    private byte empty;

    private short scriptFileId;
    private short scriptSection;

    public SCNInstructionJumpToScriptSection(SCNFile file) throws IOException {
        empty = file.readByte();
        scriptFileId = file.readShort();
        scriptSection = file.readShort();
    }

    @Override
    public String getCode() {
        return "jumpToFile " + scriptFileId + " " + scriptSection;
    }
}
