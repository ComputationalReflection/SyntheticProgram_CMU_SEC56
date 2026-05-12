package es.uniovi.reflection.sec_56.noncompliant.cmu_examples;

import java.io.FileNotFoundException;
import java.io.Serializable;
import java.io.File;

public final class Ser implements Serializable {
    File f;
    public Ser() throws FileNotFoundException {
        f  = new File("c:\\filepath\\filename");
    }
}
