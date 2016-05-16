package de.phoenixstaffel.tmdviewer;

public class Utils {
        
    public static String getGameCharacter(short value) {
        int javaSucks = Short.toUnsignedInt(value);
        
        switch(javaSucks) {
            case 0x0000: return "";
            case 0x000D: return "\n";
            
            case 0x4F82: return "0";
            case 0x5082: return "1";
            case 0x5182: return "2";
            case 0x5282: return "3";
            case 0x5382: return "4";
            case 0x5482: return "5";
            case 0x5582: return "6";
            case 0x5682: return "7";
            case 0x5782: return "8";
            case 0x5882: return "9";

            case 0x6082: return "A";
            case 0x6182: return "B";
            case 0x6282: return "C";
            case 0x6382: return "D";
            case 0x6482: return "E";
            case 0x6582: return "F";
            case 0x6682: return "G";
            case 0x6782: return "H";
            case 0x6882: return "I";
            case 0x6982: return "J";
            case 0x6A82: return "K";
            case 0x6B82: return "L";
            case 0x6C82: return "M";
            case 0x6D82: return "N";
            case 0x6E82: return "O";
            case 0x6F82: return "P";
            case 0x7082: return "Q";
            case 0x7182: return "R";
            case 0x7282: return "S";
            case 0x7382: return "T";
            case 0x7482: return "U";
            case 0x7582: return "V";
            case 0x7682: return "W";
            case 0x7782: return "X";
            case 0x7882: return "Y";
            case 0x7982: return "Z";

            case 0x8182: return "a";
            case 0x8282: return "b";
            case 0x8382: return "c";
            case 0x8482: return "d";
            case 0x8582: return "e";
            case 0x8682: return "f";
            case 0x8782: return "g";
            case 0x8882: return "h";
            case 0x8982: return "i";
            case 0x8A82: return "j";
            case 0x8B82: return "k";
            case 0x8C82: return "l";
            case 0x8D82: return "m";
            case 0x8E82: return "n";
            case 0x8F82: return "o";
            case 0x9082: return "p";
            case 0x9182: return "q";
            case 0x9282: return "r";
            case 0x9382: return "s";
            case 0x9482: return "t";
            case 0x9582: return "u";
            case 0x9682: return "v";
            case 0x9782: return "w";
            case 0x9882: return "x";
            case 0x9982: return "y";
            case 0x9A82: return "z";
            
            case 0x4081: return " ";
            case 0x4281: return ".";
            case 0x4381: return ",";
            case 0x4681: return ":";
            case 0x4781: return ";";
            case 0x4881: return "?";
            case 0x4981: return "!";
            case 0x7581: return "'";
            case 0x7681: return "\"";
            case 0x7C81: return "-";

            case 0x0005: return "<PLAYER>";
            case 0x0006: return "<DIGIMON>";
            case 0x0007: return "<DIGIMONTYPE>";
            case 0x000A: return "<BITS>";
            case 0x000B: return "<POINTS>";

            case 0x0011: return "<CURRENT SONG>";

            case 0x0013: return "<TOURNAMENTS WON>";
            case 0x0014: return "<ARENA WINS>";
            case 0x0015: return "<ARENA LOSSES>";
            
            //Colors
            case 0x0A01: return "<ORANGE>";
            case 0x0901: return "<GREY>";
            case 0x0801: return "<BLACK>";
            case 0x0701: return "<YELLOW>";
            case 0x0601: return "<LIGHTBLUE>";
            case 0x0501: return "<GREEN>";
            case 0x0401: return "<PINK>";
            case 0x0301: return "<RED>";
            case 0x0201: return "<BLUE>";
            case 0x0101: return "<WHITE>";
            
            case 0x0104: return "<PROSPERITY>";
            //as stored in memory pstat 69, not running time
            case 0x6904: return "<YEAR>";
            case 0x6A04: return "<DAY>";
            case 0x6B04: return "<HOUR>";
            case 0x6C04: return "<MINUTE>";
            
            case 0x9B81: return "<O>";
            case 0xA081: return "<SQUARE>";
            case 0xA281: return "<X>";
            case 0x7E81: return "<TRIANGLE>";
            
            //TODO everything from here is unproven
            case 0x0010: return "<DISCOUNT>";

            //case 0x0012: return: "<CURRENT TOURNAMENT>";
            case 0x6707: return "<DIGIMONTYPE>";
            
            //TODO not even remotely proven
            case 0xF911: return "<SELECTED TRACK>";
            case 0xF909: return "<SELECTED ITEM>";
            case 0x6E09: return "<TREASURE ITEM>";
            case 0xC809: return "<SOME ITEM>"; //TODO FIGURE THIS ONE OUT!
            case 0x0312: return "<SELECTED TOURNAMENT>";
            case 0xF907: return "<CARD>";
            case 0xF308: return "<LOST MOVE>";
            
            default: 
                System.out.println("k: " + value);
                return "#";
            
        }
    }
}
