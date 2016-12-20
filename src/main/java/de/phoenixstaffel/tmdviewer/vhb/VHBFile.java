package de.phoenixstaffel.tmdviewer.vhb;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.phoenixstaffel.tmdviewer.GameFile;

/*
 * 
 * VAB Header
 * ID
 * Version
 * VAB ID
 * VAB Size
 * Reserved Space
 * Number of Programs
 * Number of Tones
 * Number of VAGS (Samples)
 * Master Volume
 * Master Pan
 * Bank Attributes 1
 * Bank Attributes 2
 * Reserved Space
 * Program Table
 * Tone Attribute Table
 * Vag Pointer Table
 * VAG Sizes
 * Instrument
 * 
 * VAB is basically telling the samples (the vags) what to do. like which pitch, which tone and stuff like that
 * VAG on the other hand is pretty close to WAV
 * 
 * it's storing samples in a raw, headerless format
 * the SEQ format is kinda funny really
 * 
 * it's basically really a sequence of "press note" "release note"
 */
public class VHBFile extends GameFile {
    
    private int id;
    private int version;
    private int vabID;
    private int waveformSize;
    private short systemReserved1;
    private short numberOfPrograms;
    private short numberOfTones;
    private short vagCount;
    private byte masterVolume;
    private byte masterPan;
    private byte bankAttr1;
    private byte bankAttr2;
    private int systemReserved2;
    private ProgramAttribute[] programmAttributeTable = new ProgramAttribute[128];
    private ToneAttribute[] toneAttributeTable;
    
    private short[] vagOffsetTable = new short[512 / 2];
    
    private List<VAGFile> vags = new ArrayList<>();
    
    public VHBFile(File file) throws IOException {
        super(file);
        
        load();
        
        System.out.println("Finished");
    }
    
    private void load() throws IOException {
        
        while ((id = readInt()) != 0x56414270);
        
        version = readInt();
        vabID = readInt();
        waveformSize = readInt();
        systemReserved1 = readShort();
        numberOfPrograms = readShort();
        numberOfTones = readShort();
        vagCount = readShort();
        masterVolume = readByte();
        masterPan = readByte();
        bankAttr1 = readByte();
        bankAttr2 = readByte();
        systemReserved2 = readInt();
        
        toneAttributeTable = new ToneAttribute[16 * numberOfPrograms];
        System.out.println(waveformSize + " " + numberOfPrograms + " " + numberOfTones + " " + vagCount);
        
    }
    
}

class ProgramAttribute {
    // 16 byte each
}

class ToneAttribute {
    // 32 byte each
}

class VAGFile {
    // any size
}
