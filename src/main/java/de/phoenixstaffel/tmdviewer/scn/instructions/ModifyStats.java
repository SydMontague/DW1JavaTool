package de.phoenixstaffel.tmdviewer.scn.instructions;

enum ModifyStats {
    OFFENSE(0),
    DEFENSE(1),
    SPEED(2),
    BRAINS(3),
    MAXHP(4),
    MAXMP(5),
    CURRENTHP(6),
    CURRENTMP(7),
    TIREDNESS(8),
    HAPPINESS(9),
    DISCIPLINE(10),
    VIRUS(12),
    LIFETIME(13),
    MERIT(14),
    STARTED_BATTLES(15),
    FLED_BATTLES(16),
    TOURNAMENTS_WON(17), 
    TOURNAMENT_POINTS(18), //TODO unclear, got 3 for winning, though
    TOURNAMENTS_LOST(19), 
    WEIGHT(20),
    TAMER_LEVEL(21);
    
    private int index;
    
    private ModifyStats(int index) {
        this.index = index;
    }

    public static ModifyStats get(byte readByte) {
        for(ModifyStats stat : values())
            if(stat.index == readByte)
                return stat;
        
        return null;
    }
}