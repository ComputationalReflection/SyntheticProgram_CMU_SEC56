package es.uniovi.reflection.sec_56.noncompliant;

import java.io.File;
import java.io.Serializable;

public class SEC_56_Noncompliant_NotImplementedSerializable {
    public File f;
    public transient File tf;
    private String strVar;
    private transient String tStrVar;

    static class StaticInnerClass implements Serializable {
        private File staticInnerFileVar;
    }

    class InnerClass implements Serializable {
        private File innerFileVar;
    }
}
