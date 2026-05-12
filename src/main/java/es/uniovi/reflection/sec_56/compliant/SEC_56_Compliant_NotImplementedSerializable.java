package es.uniovi.reflection.sec_56.compliant;

import java.io.File;
import java.io.Serializable;

public class SEC_56_Compliant_NotImplementedSerializable {
    public File f;
    public transient File tf;
    private String strVar;
    private transient String tStrVar;

    static class StaticInnerClass implements Serializable {
        private transient File staticInnerFileVar;
    }

    class InnerClass implements Serializable {
        private transient File innerFileVar;
    }
}
