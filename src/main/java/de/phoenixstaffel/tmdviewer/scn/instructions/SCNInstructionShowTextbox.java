package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.Utils;
import de.phoenixstaffel.tmdviewer.scn.SCNFile;

@SuppressWarnings("unused")
public class SCNInstructionShowTextbox implements SCNInstruction {
    private static final byte FIRST = 0x1A;
    private byte empty;

    private List<Short> chars = new ArrayList<>();

    public SCNInstructionShowTextbox(SCNFile file, long end) throws IOException {
        empty = file.readByte();

        String letter;
        do {
            short value = file.readShort();
            chars.add(value);
            letter = Utils.getGameCharacter(value);
        } while (!letter.equals("") && file.getChannel().position() < end);
    }

    @Override
    public String getCode() {
        StringBuilder builder = new StringBuilder();
        for (short value : chars) {
            String c = Utils.getGameCharacter(value);
            if (c.equals("\n"))
                c = "\\n";

            builder.append(c);
        }

        return "showTextbox " + builder.toString();
    }
}
