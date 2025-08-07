package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

//defines what Digimon can enter what cup - unknown what section refers to what cup, though
@SuppressWarnings("unused")
public class SCNInstructionUnknown6B implements SCNInstruction {
    private static final byte FIRST = 0x6B;
    private byte empty;

    private List<Byte> values = new ArrayList<>();

    public SCNInstructionUnknown6B(SCNFile file) throws IOException {
        empty = file.readByte();

        byte value;

        while ((value = file.readByte()) != -1)
            values.add(value);

        values.add((byte) -1);
    }

    @Override
    public String getCode() {
        return "unknown6B " + values.stream().map(a -> a.toString()).collect(Collectors.joining(" "));
    }
}
