package es.uniovi.reflection.sec_56.compliant.cmu_examples.sol1;

import java.io.FileNotFoundException;
import java.io.Serializable;
import java.io.File;

public final class Ser {
    File f;
    public Ser() throws FileNotFoundException {
        f  = new File("c:\\filepath\\filename");
    }
}
