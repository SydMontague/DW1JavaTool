package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public class SCNInstructionIf implements SCNInstruction {
    private static final byte FIRST = 0x19;
    
    private byte empty;
    
    private List<IfComperator> comperators = new ArrayList<>();
    
    private short then;
    private short target;
    private short endIf;
    
    public SCNInstructionIf(SCNFile file, long end) throws IOException {
        empty = file.readByte();
        
        short current;// = file.readShort();
        while ((current = file.readShort()) != 0x18 && file.getChannel().position() < (end - 2)) {
            comperators.add(new IfComperator(current, file));
        }
        
        then = current;
        target = file.readShort();
        endIf = file.readShort();
    }
    
    class IfComperator {
        private static final int ACTOR_MASK = 0x00000030;
        private static final int LINK_MASK = 0x000000C0;
        private static final int OPERATION_MASK = 0x0000000F;
        
        private ComperatorActor actor;
        private ComperatorLink link;
        private ComperatorOperation operation;
        private byte op1;
        private byte op2;
        
        private int optionalAmount;
        
        public IfComperator(short instr, SCNFile file) throws IOException {
            actor = ComperatorActor.get(Short.toUnsignedInt(instr) & ACTOR_MASK);
            link = ComperatorLink.get(Short.toUnsignedInt(instr) & LINK_MASK);
            operation = ComperatorOperation.get(Short.toUnsignedInt(instr) & OPERATION_MASK);
            
            this.op1 = file.readByte();
            this.op2 = file.readByte();
            
            //System.out.println(actor + " " + link + " " + operation + " " + op1 + " " + op2);
            
            if(actor == ComperatorActor.ITEM)
            {
                if(operation == ComperatorOperation.DUNNO || operation == ComperatorOperation.IS_TRUE || operation == ComperatorOperation.IS_FALSE)
                    optionalAmount = file.readShort();
                else if(operation == ComperatorOperation.DUNNO2)
                    optionalAmount = file.readInt();
            }
            
        }
    }
    
    enum ComperatorActor {
        VALUE,
        ITEM;
        
        public static ComperatorActor get(int value) {
            switch(value) {
                case 0x0000:
                    return VALUE;
                case 0x0020:
                    //System.out.println("Item link");
                    return ITEM;
                default:
                    throw new UnsupportedOperationException("Unknown ComperatorActor found: " + Integer.toHexString(value));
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
        IS_TRUE,
        IS_FALSE,
        GREATER_EQUALS,
        GREATER_THAN,
        SMALLER_THAN,
        DUNNO,
        DUNNO2,
        DUNNO3,
        DUNNO4,
        DUNNO5,
        DUNNO6;
        
        public static ComperatorOperation get(int value) {
            switch(value)
            {
                case 0x0000:
                    return IS_TRUE;
                case 0x0001:
                    return IS_FALSE;
                case 0x0002:
                    //System.out.println("Dunno6 comperator - inventory?");
                    return DUNNO6;
                case 0x0003:
                    //System.out.println("Dunno5 comperator - inventory?");
                    return DUNNO5;
                case 0x0004:
                    //System.out.println("Dunno comperator - inventory?");
                    return DUNNO;
                case 0x0005:
                    //System.out.println("Dunno2 comperator");
                    return DUNNO2;
                case 0x0008:
                    //System.out.println("Dunno3 comperator");
                    return DUNNO3;
                case 0x0009:
                    //System.out.println("Dunno4 comperator");
                    return DUNNO4;
                case 0x000A:
                    return GREATER_EQUALS;
                case 0x000B:
                    return GREATER_THAN;
                case 0x000D:
                    return SMALLER_THAN;
                default:
                    throw new UnsupportedOperationException("Unknown ComperatorOperation found: " + Integer.toHexString(value));
            }
        }
    }
}
