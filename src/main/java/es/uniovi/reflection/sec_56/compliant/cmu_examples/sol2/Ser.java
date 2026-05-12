package es.uniovi.reflection.sec_56.compliant.cmu_examples.sol2;

import java.io.FileNotFoundException;
import java.io.Serializable;
import java.io.File;

public final class Ser implements Serializable {
    transient File f;
    public Ser() throws FileNotFoundException {
        f  = new File("c:\\filepath\\filename");
    }
}
