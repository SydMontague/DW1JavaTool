package de.phoenixstaffel.tmdviewer;

import java.nio.charset.Charset;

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
                    byte[] b = { (byte) (value & 0xFF), (byte) (value >> 0x08) };
                    String s = new String(b, Charset.forName("Shift_JIS"));
                    return s;
        }
    }
    
    public static String convertToHex(String str) {
        StringBuilder b = new StringBuilder();
        
        for(char c : str.toCharArray()) {            
            
            switch(c) {
                default: b.append("00 00 "); break;
                case '\n': b.append("0D 00 "); break;
                
                case '0': b.append("82 4F "); break;
                case '1': b.append("82 50 "); break;
                case '2': b.append("82 51 "); break;
                case '3': b.append("82 52 "); break;
                case '4': b.append("82 53 "); break;
                case '5': b.append("82 54 "); break;
                case '6': b.append("82 55 "); break;
                case '7': b.append("82 56 "); break;
                case '8': b.append("82 57 "); break;
                case '9': b.append("82 58 "); break;

                case 'A': b.append("82 60 "); break;
                case 'B': b.append("82 61 "); break;
                case 'C': b.append("82 62 "); break;
                case 'D': b.append("82 63 "); break;
                case 'E': b.append("82 64 "); break;
                case 'F': b.append("82 65 "); break;
                case 'G': b.append("82 66 "); break;
                case 'H': b.append("82 67 "); break;
                case 'I': b.append("82 68 "); break;
                case 'J': b.append("82 69 "); break;
                case 'K': b.append("82 6A "); break;
                case 'L': b.append("82 6B "); break;
                case 'M': b.append("82 6C "); break;
                case 'N': b.append("82 6D "); break;
                case 'O': b.append("82 6E "); break;
                case 'P': b.append("82 6F "); break;
                case 'Q': b.append("82 70 "); break;
                case 'R': b.append("82 71 "); break;
                case 'S': b.append("82 72 "); break;
                case 'T': b.append("82 73 "); break;
                case 'U': b.append("82 74 "); break;
                case 'V': b.append("82 75 "); break;
                case 'W': b.append("82 76 "); break;
                case 'X': b.append("82 77 "); break;
                case 'Y': b.append("82 78 "); break;
                case 'Z': b.append("82 79 "); break;

                case 'a': b.append("82 81 "); break;
                case 'b': b.append("82 82 "); break;
                case 'c': b.append("82 83 "); break;
                case 'd': b.append("82 84 "); break;
                case 'e': b.append("82 85 "); break;
                case 'f': b.append("82 86 "); break;
                case 'g': b.append("82 87 "); break;
                case 'h': b.append("82 88 "); break;
                case 'i': b.append("82 89 "); break;
                case 'j': b.append("82 8A "); break;
                case 'k': b.append("82 8B "); break;
                case 'l': b.append("82 8C "); break;
                case 'm': b.append("82 8D "); break;
                case 'n': b.append("82 8E "); break;
                case 'o': b.append("82 8F "); break;
                case 'p': b.append("82 90 "); break;
                case 'q': b.append("82 91 "); break;
                case 'r': b.append("82 92 "); break;
                case 's': b.append("82 93 "); break;
                case 't': b.append("82 94 "); break;
                case 'u': b.append("82 95 "); break;
                case 'v': b.append("82 96 "); break;
                case 'w': b.append("82 97 "); break;
                case 'x': b.append("82 98 "); break;
                case 'y': b.append("82 99 "); break;
                case 'z': b.append("82 9A "); break;
                
                case ' ': b.append("81 40 "); break;
                case '.': b.append("81 42 "); break;
                case ',': b.append("81 43 "); break;
                case ':': b.append("81 46 "); break;
                case ';': b.append("81 47 "); break;
                case '?': b.append("81 48 "); break;
                case '!': b.append("81 49 "); break;
                case '\'': b.append("81 75 "); break;
                case '"': b.append("81 76 "); break;
                case '-': b.append("81 7C "); break;
            }
        }
        
        return b.toString();
    }
}
