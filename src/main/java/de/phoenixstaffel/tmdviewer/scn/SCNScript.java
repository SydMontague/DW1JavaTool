package de.phoenixstaffel.tmdviewer.scn;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import de.phoenixstaffel.tmdviewer.scn.instructions.SCNInstruction;

public class SCNScript {
    private short headerSize;
    private Map<Short, Short> pointerMap = new HashMap<>();

    private Map<Long, SCNInstruction> instructionList = new TreeMap<>();

    public SCNScript(SCNFile file) throws IOException {
        this(file, file.getChannel().size());
    }

    public SCNScript(SCNFile file, long end) throws IOException {
        long start = file.getChannel().position();
        headerSize = file.readShort();

        while (true) {
            short section = file.readShort();

            if (section == -1)
                break;

            pointerMap.put(section, file.readShort());
        }

        while (file.getChannel().position() < end)
            instructionList.put(file.getChannel().position() - start, SCNInstruction.craft(file.readByte(), file, end));
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        DecimalFormat f = new DecimalFormat("000000 ");

        for (Entry<Long, SCNInstruction> instr : instructionList.entrySet())
            b.append(f.format(instr.getKey())).append(instr.getValue().getCode()).append("\n");

        return b.toString();
    }
}
