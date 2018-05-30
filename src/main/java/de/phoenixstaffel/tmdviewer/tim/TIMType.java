package de.phoenixstaffel.tmdviewer.tim;

enum TIMType {
    FOUR_BIT_PALETTE(4),
    EIGHT_BIT_PALETTE(8),
    REAL_COLOR(16),
    TRUE_COLOR(24);
    
    private int bpp;
    
    private TIMType(int bpp) {
        this.bpp = bpp;
    }
    
    public static TIMType valueOf(int value) {
        switch (value & 0b111) {
            case 0x00:
                return FOUR_BIT_PALETTE;
            case 0x01:
                return EIGHT_BIT_PALETTE;
            case 0x02:
                return REAL_COLOR;
            case 0x03:
                return TRUE_COLOR;
            default: 
                throw new IllegalArgumentException("Illegal TIMType value given: " + value);
        }
    }
    
    public int getBPP() {
        return bpp;
    }
}
