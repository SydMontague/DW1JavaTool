package de.phoenixstaffel.tmdviewer.scn.instructions.ifoperations;

/**
 * Lists all possible comparing operations
 */
public enum Comperator {
    NOT_EQUALS((byte) 0, "!="),
    EQUALS((byte) 1, "=="),
    SMALLER_THAN((byte) 2, "<"),
    GREATER_THAN((byte) 3, ">"),
    SMALLER_EQUALS((byte) 4, "<="),
    GREATER_EQUALS((byte) 5, ">=");
    
    private byte id;
    private String sign;
    
    private Comperator(byte id, String sign) {
        this.id = id;
        this.sign = sign;
    }
    
    public static Comperator get(byte id) {
        for (Comperator c : values())
            if (c.id == id)
                return c;
            
        return null;
    }
    
    public String getSign() {
        return sign;
    }
}
