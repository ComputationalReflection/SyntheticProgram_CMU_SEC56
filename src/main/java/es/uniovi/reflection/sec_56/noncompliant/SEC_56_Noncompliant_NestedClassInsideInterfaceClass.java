package es.uniovi.reflection.sec_56.noncompliant;

import java.io.File;
import java.io.Serializable;

public interface SEC_56_Noncompliant_NestedClassInsideInterfaceClass{
    void method();

    class NestedClass implements Serializable {
        protected File nestedClassFileVar;
    }
}
