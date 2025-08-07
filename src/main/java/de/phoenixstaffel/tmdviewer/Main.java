package de.phoenixstaffel.tmdviewer;

import java.io.File;
import java.io.IOException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;
import de.phoenixstaffel.tmdviewer.scn.SCNScript;

public class Main {

    public static void main(String[] args) throws IOException {

        SCNScript[] s = new SCNFile(new File("OriginalFiles/JP-BonBon/DG.SCN"), 224).getScripts();

        for (int i = 0; i < s.length; i++) {
            if (s[i] == null) {
                System.out.println(i + " is null");
                continue;
            }
            System.out.println("== Script ID " + i + " == " + Long.toHexString(s[i].getStart()));
            System.out.println(s[i].toString());

        }
    }
}