package es.uniovi.reflection.sec_56.compliant;

import java.io.FileReader;
import java.io.Serializable;

public class WellSerializedClass implements Serializable {
    protected transient FileReader wellSerializedClassFileReaderVar;
    private String wellSerializedClassStrVar;
}
