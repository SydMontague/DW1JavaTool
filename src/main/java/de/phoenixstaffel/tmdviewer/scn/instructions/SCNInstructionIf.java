package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

//TODO clean up, add more of a structure to it (accounting to the variable size of comparators)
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
        while ((current = file.readShort()) != 0x18 && file.getChannel().position() < (end - 2)) {
            comperators.add(new IfComperator(current, file));
        }
        
        then = current;
        target = file.readShort();
        endIf = file.readShort();
    }
    
    class IfComperator {
        private static final int LINK_MASK = 0x000000C0;
        private static final int OPERATION_MASK = 0x0000003F;
        
        private ComperatorLink link;
        private ComperatorOperation operation;
        private byte op1;
        private byte op2;
        
        private int optionalAmount;
        
        public IfComperator(short instr, SCNFile file) throws IOException {
            link = ComperatorLink.get(Short.toUnsignedInt(instr) & LINK_MASK);
            operation = ComperatorOperation.get(Short.toUnsignedInt(instr) & OPERATION_MASK);
            
            this.op1 = file.readByte();
            this.op2 = file.readByte();
            
            switch(operation)
            {
                case COMPARE_STATS:
                case COMPARE_CARDS:
                case COMPARE_INVENTORY:
                    optionalAmount = file.readShort();
                    break;
                case COMPARE_MONEY:
                    optionalAmount = file.readInt();
                    break;
            }
        }
    }
    
    enum ComperatorLink {
        NONE,
        OR,
        AND,
        ITEM;
        
        public static ComperatorLink get(int value) {
            switch (value) {
                case 0x0000:
                    return NONE;
                case 0x0040:
                    return OR;
                case 0x0080:
                    return AND;
                default:
                    throw new UnsupportedOperationException("Unknown ComperatorLink found: " + Integer.toHexString(value));
            }
        }
    }
    
    enum ComperatorOperation {

       /* 
        * 0 - != 
        * 1 - ==
        * 2 - <
        * 3 - >
        * 4 - <=
        * 5 - >=
        */
        
        
        /**
         * Jumps if the given bit is 0.
         * Takes a 16-bit integer as pointer to a bit, starting at 0xC1596D.
         * Each bit gets indexed from LSB to MSB in ascending order.
         */
        IS_FALSE,
        /**
         * See IS_FALSE, just if the bit is 1
         */
        IS_TRUE,
        NOT_EQUALS,
        EQUALS,
        SMALLER_THAN,
        GREATER_THAN,
        SMALLER_EQUALS,
        GREATER_EQUALS,
        COMPARE_STATS,
        COMPARE_CARDS,
        /**
         * MOVE_BIT == VALUE
         */
        HAS_TECHNIQUE,
        /**
         * (CONDITION & MASK != 0) == VALUE
         */
        CONDITION_EQUALS,
        /**
         * Inventory 
         * ITEM_AMOUNT <OPERATION> VALUE
         * 
         * 0 - != 
         * 1 - ==
         * 2 - <
         * 3 - >
         * 4 - <=
         * 5 - >=
         */
        COMPARE_INVENTORY,
        /**
         * Money operation
         * MONEY <OPERATION> VALUE
         * 
         */
        COMPARE_MONEY;
        
        public static ComperatorOperation get(int value) {
            switch(value)
            {
                case 0x0000:
                    return IS_FALSE;
                case 0x0001:
                    return IS_TRUE;
                case 0x0008:
                    return NOT_EQUALS;
                case 0x0009:
                    return EQUALS;
                case 0x000A:
                    return SMALLER_THAN;
                case 0x000B:
                    return GREATER_THAN;
                case 0x000C:
                    return SMALLER_EQUALS;
                case 0x000D:
                    return GREATER_EQUALS;
                    
                case 0x0020:
                    return COMPARE_STATS;
                case 0x0021:
                    return COMPARE_CARDS;
                case 0x0022:
                    return HAS_TECHNIQUE;
                case 0x0023:
                    return CONDITION_EQUALS;
                case 0x0024:
                    return COMPARE_INVENTORY;
                case 0x0025:
                    return COMPARE_MONEY;
                default:
                    throw new UnsupportedOperationException("Unknown ComperatorOperation found: " + Integer.toHexString(value));
            }
        }
    }
}
