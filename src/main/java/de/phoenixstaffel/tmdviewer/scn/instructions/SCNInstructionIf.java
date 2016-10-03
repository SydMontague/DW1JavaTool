package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;
import de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations.IfOperation;

@SuppressWarnings("unused")
public class SCNInstructionIf implements SCNInstruction {
    private static final byte FIRST = 0x19;
    private byte empty;

    private List<IfComperator> comperators = new ArrayList<>();

    private short then;
    private short target;
    private short endIf;

    public SCNInstructionIf(SCNFile file, long end) throws IOException {
        empty = file.readByte();

        short current;
        while ((current = file.readShort()) != 0x18 && file.getChannel().position() < (end - 2))
            comperators.add(new IfComperator(current, file));

        then = current;
        target = file.readShort();
        endIf = file.readShort();
    }

    @Override
    public String getCode() {
        StringBuilder b = new StringBuilder("if ");

        for (IfComperator cmp : comperators)
            b.append(cmp.getCode());

        b.append("then ").append(target);
        return b.toString();
    }

    class IfComperator {
        private static final int LINK_MASK = 0x000000C0;
        private static final int OPERATION_MASK = 0x0000003F;

        private ComperatorLink link;
        private IfOperation op;

        public IfComperator(short instr, SCNFile file) throws IOException {
            link = ComperatorLink.get(Short.toUnsignedInt(instr) & LINK_MASK);

            op = IfOperation.craft((short) (Short.toUnsignedInt(instr) & OPERATION_MASK), file);
        }

        public String getCode() {
            StringBuilder b = new StringBuilder();
            if (link != ComperatorLink.NONE)
                b.append(link).append(" ");

            b.append(op.getCode()).append(" ");

            return b.toString();
        }
    }

    enum ComperatorLink {
        NONE,
        OR,
        AND;

        public static ComperatorLink get(int value) {
            switch (value) {
                case 0x0000:
                    return NONE;
                case 0x0040:
                    return AND;
                case 0x0080:
                    return OR;
                default:
                    throw new UnsupportedOperationException(
                            "Unknown ComperatorLink found: " + Integer.toHexString(value));
            }
        }
    }
}
