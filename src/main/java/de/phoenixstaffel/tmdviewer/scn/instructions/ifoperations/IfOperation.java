package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public interface IfOperation {
    public static IfOperation craft(short firstShort, SCNFile file) throws IOException {
        Instruction instr = Instruction.get(firstShort);
        
        try {
            return instr.getInstruction().getConstructor(SCNFile.class).newInstance(file);
        }
        catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
                | NoSuchMethodException | SecurityException e) {
            System.out.println(instr + " has a malformated constructor! " + file.getChannel().position());
            e.printStackTrace();
            return null;
        }
    }
    
    enum Instruction {
        IS_FALSE((short) 0, IsFalseInstruction.class),
        IS_TRUE((short) 1, IsTrueInstruction.class),
        NOT_EQUALS((short) 8, NotEqualsInstruction.class),
        EQUALS((short) 9, EqualsInstruction.class),
        SMALLER_THAN((short) 10, SmallerThanInstruction.class),
        GREATER_THAN((short) 11, GreaterThanInstruction.class),
        SMALLER_EQUALS((short) 12, SmallerEqualsInstruction.class),
        GREATER_EQUALS((short) 13, GreaterEqualsInstruction.class),
        COMPARE_STATS((short) 32, CompareStatsInstruction.class),
        COMPARE_CARDS((short) 33, CompareCardsInstruction.class),
        HAS_TECHNIQUE((short) 34, HasTechInstruction.class),
        CONDITION_EQUALS((short) 35, ConditionEqualsInstruction.class),
        COMPARE_INVENTORY((short) 36, CompareInventoryInstruction.class),
        COMPARE_MONEY((short) 37, CompareMoneyInstruction.class);
        
        private final short value;
        private final Class<? extends IfOperation> instruction;
        
        private Instruction(short value, Class<? extends IfOperation> clazz) {
            this.value = value;
            instruction = clazz;
        }
        
        public short getValue() {
            return value;
        }
        
        public static Instruction get(short value) {
            for (Instruction i : values())
                if (i.getValue() == value)
                    return i;
                
            throw new UnsupportedOperationException(
                    "No instruction for " + Integer.toHexString(Short.toUnsignedInt(value)) + " found.");
        }
        
        public Class<? extends IfOperation> getInstruction() {
            return instruction;
        }
    }
    
    public String getCode();
}
