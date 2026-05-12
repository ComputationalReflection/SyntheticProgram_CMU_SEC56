package es.uniovi.reflection.sec_56.compliant;

import java.io.File;
import java.io.Serializable;

public interface SEC_56_Compliant_NestedClassInsideInterfaceClass{
    void method();

    class NestedClass implements Serializable {
        protected transient File nestedClassFileVar;
    }
}
