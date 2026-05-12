package es.uniovi.reflection.sec_56.noncompliant;

import java.io.File;
import java.io.Serializable;

public class BadlySerializedClass implements Serializable {
    protected File badlySerializedClassFileVar;
    private String badlySerializedClassStrVar;
}
